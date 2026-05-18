package com.example.feature_notes.ui.notes

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.feature_notes.mapper.mapToNoteListViewTypeUio
import com.example.feature_notes.mapper.toNote
import com.example.feature_notes.mapper.toNoteUio
import com.example.feature_notes.mapper.toSettingsUio
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.models.SettingsUio
import com.example.feature_notes.models.update
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.k.shared_di.notes.notes.NotesModule
import ru.k.shared_di.notes.settings.SettingsModule

@OptIn(FlowPreview::class)
class NotesViewModel(
    private val notesModule: NotesModule,
    private val settingsModule: SettingsModule,
) : ViewModel() {

    private val _notesState = MutableStateFlow<NotesState>(NotesState.Initial)
    val notesState = _notesState.asStateFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e(TAG, "Error occurred during coroutine execution", throwable)
    }

    private val viewModelScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default + coroutineExceptionHandler,
    )

    val settings = settingsModule.getSettingsUseCase()
        .map { it.toSettingsUio() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    init {
        viewModelScope.launch {
            settings.collect { newSettings ->
                newSettings?.let {
                    val currentContent = _notesState.value
                    if (currentContent is NotesState.Content) {
                        getNotesSplitByDate()
                    }
                }
            }
        }
    }

    fun onAction(action: NotesAction) {
        when (action) {
            NotesAction.NavigateToCreate -> notesModule.navigation.navigateToCreate()
            NotesAction.GetNotesSplitByDate -> getNotesSplitByDate()
            is NotesAction.NavigateToDetails -> notesModule.navigation.navigateToCreate(action.note?.id)
            is NotesAction.UpdateNotePin -> updateNotePin(action.note)
            is NotesAction.UpdateNoteRead -> updateNoteRead(action.note)
            is NotesAction.SearchNotes -> search(action.query)
            is NotesAction.DeleteNote -> deleteNote(action.note)
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }

    private fun search(query: String) {
        viewModelScope.launch(notesModule.dispatcherProvider.default) {
            val currentContent = _notesState.value.content()
            _notesState.emit(NotesState.Content(currentContent.copy(searchQuery = query)))
            // TODO(add debounce)
            performSearch(query)
        }
    }

    private fun performSearch(query: String) {
        viewModelScope.launch(notesModule.dispatcherProvider.default) {
            val currentContent = _notesState.value.content()
            val notesList = currentContent.notes

            val searchResult = if (query.isEmpty()) {
                notesModule.splitNotesByDateUseCase(
                    notesList.map { it.toNote() },
                    currentContent.chunkSize,
                )
                    .mapToNoteListViewTypeUio()
            } else {
                notesList
                    .filter { note ->
                        query.lowercase().trim() in note.title.lowercase()
                    }
                    .sortedByDescending { it.isPinned }
                    .map { NoteListViewTypeUio.SingleNote(it) }
            }

            _notesState.emit(
                NotesState.Content(
                    currentContent.copy(notesToShow = searchResult),
                ),
            )
        }
    }

    private fun getNotesSplitByDate() {
        viewModelScope.launch(notesModule.dispatcherProvider.default) {
            val settingsValue = settings.first { it != null }
            val chunkSize = requireNotNull(settingsValue?.stackMaxSize)

            _notesState.emit(NotesState.Loading)
            delay(1000) // simulate loading. only for shimmer demo
            notesModule.getNotesUseCase().onSuccess { notes ->
                _notesState.emit(NotesState.Content(NotesContent()))
                val notesViewTypes = notesModule.splitNotesByDateUseCase(notes, chunkSize)
                _notesState.emit(
                    NotesState.Content(
                        NotesContent(
                            chunkSize = chunkSize,
                            notes = notes.map { it.toNoteUio() },
                            notesToShow = notesViewTypes.mapToNoteListViewTypeUio(),
                        ),
                    ),
                )
            }.onFailure { e ->
                _notesState.emit(NotesState.Error(e.message))
            }
        }
    }

    private fun updateNotePin(note: NoteUio) {
        viewModelScope.launch(notesModule.dispatcherProvider.default) {
            val noteToUpdate = note.copy(isPinned = !note.isPinned)
            notesModule.updateNoteUseCase(noteToUpdate.toNote())
                .onSuccess { updatedNote ->
                    val updatedNoteUio = updatedNote.toNoteUio()
                    val currentContent = _notesState.value.content()

                    _notesState.emit(
                        NotesState.Content(
                            currentContent.copy(
                                notes = currentContent.notes.map {
                                    if (it.id == updatedNoteUio.id) updatedNoteUio else it
                                },
                                notesToShow = currentContent.notesToShow.map {
                                    it.update(updatedNoteUio)
                                }
                            )
                        )
                    )
                }.onFailure { e ->
                    _notesState.emit(NotesState.Error(e.message))
                }
        }
    }

    private fun updateNoteRead(note: NoteUio) {
        viewModelScope.launch(notesModule.dispatcherProvider.default) {
            val noteToUpdate = note.copy(isRead = !note.isRead)
            notesModule.updateNoteUseCase(noteToUpdate.toNote())
                .onSuccess { updatedNote ->
                    val updatedNote = updatedNote.toNoteUio()
                    val notes = _notesState.value.content().notesToShow
                    val updatedNotes = notes.map { it.update(updatedNote) }
                    _notesState.emit(NotesState.Content(NotesContent(notesToShow = updatedNotes)))
                }.onFailure { e ->
                    _notesState.emit(NotesState.Error(e.message))
                }
        }
    }

    private fun deleteNote(note: NoteUio) {
        viewModelScope.launch(notesModule.dispatcherProvider.default) {
            notesModule.deleteNoteUseCase(note.toNote())
                .onSuccess { note ->
                    val content = _notesState.value.content()
                    val notes = content.notes - note.toNoteUio()
                    val notesToShow = notesModule.splitNotesByDateUseCase(
                        notes.map { it.toNote() },
                        content.chunkSize
                    ).mapToNoteListViewTypeUio()
                    _notesState.emit(
                        NotesState.Content(
                            content.copy(
                                notes = notes,
                                notesToShow = notesToShow,
                            )
                        )
                    )
                }.onFailure { e ->
                    _notesState.emit(NotesState.Error(e.message))
                }
        }
    }

    companion object {
        const val TAG = "NOTES_VIEW_MODEL"
    }
}
