package com.example.noteslist.feature.main

import androidx.lifecycle.ViewModel
import com.example.noteslist.core.notes.LocalNoteRepository
import com.example.noteslist.domain.notes.usecases.GetNotesSplitByDateUseCase
import com.example.noteslist.domain.notes.usecases.UpdateNoteUseCase
import com.example.noteslist.feature.main.models.NoteUio
import com.example.noteslist.utils.mapper.note.toNoteUio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// TODO("create di for creating objects and viewModel provider")
class MainViewModel(
    private val getNotesSplitByDateUseCase: GetNotesSplitByDateUseCase = GetNotesSplitByDateUseCase(
        LocalNoteRepository(),
    ),
    private val updateNoteUseCase: UpdateNoteUseCase = UpdateNoteUseCase(LocalNoteRepository()),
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
            getNotesSplitByDateUseCase(chunkSize)
                .onSuccess { notes ->
                    _mainState.emit(
                        MainState.Content(
                            MainContent(
                                notes.map { notes ->
                                    notes.map { note ->
                                        note.toNoteUio()
                                    }
                                },
                            ),
                        ),
                    )
                }
                .onFailure { e ->
                    _mainState.emit(MainState.Error(e.message ?: "Unknown error"))
                }
        }
    }

    private fun updateNote(note: NoteUio) {
//        viewModelScope.launch {
//            updateNoteUseCase(note.toNote())
//                .onSuccess { note ->
//                    val updatedNote = note.toNoteUio()
//                    if (_mainState.value is MainState.Content) {
//                        val notes = (_mainState.value as MainState.Content).content.notes
//                        val updatedNotes =
//                            notes.map { if (it.id == updatedNote.id) updatedNote else it }
//                        _mainState.emit(MainState.Content(MainContent(updatedNotes)))
//                    } else {
//                        _mainState.emit(MainState.Error("Unknown state"))
//                    }
//                }
//                .onFailure { e ->
//                    _mainState.emit(MainState.Error(e.message ?: "Unknown error"))
//                }
//        }
    }
}
