package com.example.feature_notes.ui.notes

import androidx.lifecycle.ViewModel
import com.example.feature_notes.mapper.mapToNoteListViewTypeUio
import com.example.feature_notes.mapper.toNote
import com.example.feature_notes.mapper.toNoteUio
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.k.shared_di.notes.notes.NotesModule

class NotesViewModel(
    private val dependencies: NotesModule,
) : ViewModel() {

    private val notesList = mutableListOf<NoteUio>()
    private val _notesState = MutableStateFlow<NotesState>(NotesState.Initial)
    val notesState = _notesState.asStateFlow()

    private val viewModelScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default,
    )

    fun onAction(action: NotesAction) {
        when (action) {
            is NotesAction.GetNotesSplitByDate -> getNotesSplitByDate(action.chunkSize)
            is NotesAction.UpdateNote -> updateNote(action.note)
            is NotesAction.NavigateToCreate -> dependencies.navigation.navigateToCreate(action.note?.id)
            is NotesAction.SearchNotes -> search(action.query)
            is NotesAction.UpdateSearchQuery -> updateSearchQuery(action.query)
            is NotesAction.SetChunkSize -> TODO()
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }

    private fun updateSearchQuery(query: String) {
        viewModelScope.launch {
            val currentContent = _notesState.value.content()
            _notesState.emit(NotesState.Content(currentContent.copy(searchQuery = query)))
        }
    }

    private fun search(query: String) {
        viewModelScope.launch {
            val currentContent = _notesState.value.content()
            val searchResult =  if (query.isEmpty()) {
                notesList
                    .filter { query.lowercase().trim() in it.title.lowercase() }
                    .sortedByDescending { it.isPinned }
                    .map { NoteListViewTypeUio.SingleNote(it) }
//                dependencies.splitNotesByDateUseCase(notesList, 4)
//                    .onSuccess { notesViewTypes ->
//                        _notesState.emit(NotesState.Content(NotesContent(notes = notesViewTypes.mapToNoteListViewTypeUio())))
//                    }.onFailure { e ->
//                        _notesState.emit(NotesState.Error(e.message))
//                    }
            } else {
                notesList
                    .filter { query.lowercase().trim() in it.title.lowercase() }
                    .sortedByDescending { it.isPinned }
                    .map { NoteListViewTypeUio.SingleNote(it) }
            }
            _notesState.emit(NotesState.Content(currentContent.copy(notes = searchResult)))
        }
    }

    private fun getNotesSplitByDate(chunkSize: Int) {
        viewModelScope.launch {
            _notesState.emit(NotesState.Loading)
            dependencies.getNotesUseCase().onSuccess { notes ->
                    notesList.addAll(notes.map { it.toNoteUio() })
                    dependencies.splitNotesByDateUseCase(notes, chunkSize)
                        .onSuccess { notesViewTypes ->
                            _notesState.emit(NotesState.Content(NotesContent(notes = notesViewTypes.mapToNoteListViewTypeUio())))
                        }.onFailure { e ->
                            _notesState.emit(NotesState.Error(e.message))
                        }
                }.onFailure { e ->
                    _notesState.emit(NotesState.Error(e.message))
                }
        }
    }

    private fun updateNote(note: NoteUio) {
        viewModelScope.launch {
            dependencies.updateNoteUseCase(note.toNote())
                .onSuccess { updatedNote ->
                    val updatedNote = updatedNote.toNoteUio()
                    val notes = _notesState.value.content().notes
                    val updatedNotes = notes.map {
                        when (it) {
                            is NoteListViewTypeUio.NoteStack -> NoteListViewTypeUio.NoteStack(
                                it.notes.map { note ->
                                    if (note.id == updatedNote.id) updatedNote else note
                                },
                            )

                            is NoteListViewTypeUio.SingleNote -> NoteListViewTypeUio.SingleNote(
                                if (it.note.id == updatedNote.id) updatedNote else it.note,
                            )

                            is NoteListViewTypeUio.Date -> it
                        }
                    }
                    _notesState.emit(NotesState.Content(NotesContent(notes = updatedNotes)))
                }.onFailure { e ->
                    _notesState.emit(NotesState.Error(e.message))
                }
        }
    }
}
