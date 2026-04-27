package com.example.feature_notes.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.feature_notes.list.di.NotesModule
import com.example.feature_notes.list.mapper.mapToNoteListViewTypeUio
import com.example.feature_notes.list.mapper.toNote
import com.example.feature_notes.list.mapper.toNoteUio
import com.example.feature_notes.list.models.NoteListViewTypeUio
import com.example.feature_notes.list.models.NoteUio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NotesViewModel(
    private val dependencies: NotesModule,
) : ViewModel() {

    private val _mainState = MutableStateFlow<MainState>(MainState.Initial)
    val mainState = _mainState.asStateFlow()

    private val viewModelScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default,
    )

    fun onAction(action: MainAction) {
        when (action) {
            is MainAction.GetNotesSplitByDate -> getNotesSplitByDate(action.chunkSize)
            is MainAction.UpdateNote -> updateNote(action.note)
            is MainAction.NavigateToCreate -> dependencies.navigateToCreate(action.note)
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }

    private fun getNotesSplitByDate(chunkSize: Int) {
        viewModelScope.launch {
            _mainState.emit(MainState.Loading)
            dependencies.getNotesSplitByDateUseCase(chunkSize)
                .onSuccess { notes ->
                    _mainState.emit(MainState.Content(MainContent(notes.mapToNoteListViewTypeUio())))
                }
                .onFailure { e ->
                    _mainState.emit(MainState.Error(e.message ?: "Unknown error"))
                }
        }
    }

    private fun updateNote(note: NoteUio) {
        viewModelScope.launch {
            dependencies.updateNoteUseCase(note.toNote())
                .onSuccess { note ->
                    val updatedNote = note.toNoteUio()
                    if (_mainState.value is MainState.Content) {
                        val notes = (_mainState.value as MainState.Content).content.notes
                        val updatedNotes = notes.map {
                            when (it) {
                                is NoteListViewTypeUio.NoteStack ->
                                    NoteListViewTypeUio.NoteStack(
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
                        _mainState.emit(MainState.Content(MainContent(updatedNotes)))
                    } else {
                        _mainState.emit(MainState.Error("Unknown state"))
                    }
                }
                .onFailure { e ->
                    _mainState.emit(MainState.Error(e.message ?: "Unknown error"))
                }
        }
    }

    companion object {
        fun provideFactory(notesModule: NotesModule) = viewModelFactory {
            initializer {
                NotesViewModel(dependencies = notesModule)
            }
        }
    }
}
