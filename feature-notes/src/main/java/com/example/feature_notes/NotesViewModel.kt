package com.example.feature_notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data_notes.NoteRepositoryImpl
import com.example.data_notes.source.local.LocalNoteDataSource
import com.example.domain_notes.NoteRepository
import com.example.feature_notes.di.NotesComponent
import com.example.feature_notes.di.NotesComponentDependencies
import com.example.feature_notes.mapper.mapToNoteListViewTypeUio
import com.example.feature_notes.mapper.toNote
import com.example.feature_notes.mapper.toNoteUio
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.util_coroutine.provider.NoteDispatcherProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NotesViewModel(
    private val dependencies: NotesComponent,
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

                                else -> throw IllegalArgumentException("Illegal click from NotesViewModel")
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
        val factory = viewModelFactory {
            initializer {
                // TODO("now feature know about the data, need to fix it by providing components in application class")
                val deps = NotesComponent(
                    object : NotesComponentDependencies {
                        override val noteRepository: NoteRepository
                            get() = NoteRepositoryImpl(
                                LocalNoteDataSource(),
                                NoteDispatcherProvider(),
                            )

                    },
                )
                NotesViewModel(deps)
            }
        }
    }
}
