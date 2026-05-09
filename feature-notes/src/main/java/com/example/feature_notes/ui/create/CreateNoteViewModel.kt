package com.example.feature_notes.ui.create

import androidx.lifecycle.ViewModel
import com.example.feature_notes.mapper.toNote
import com.example.feature_notes.mapper.toNoteUio
import com.example.feature_notes.models.NoteUio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.k.shared_di.notes.create.CreateNoteModule

class CreateNoteViewModel(
    private val createNoteModule: CreateNoteModule,
) : ViewModel() {

    private val _state = MutableStateFlow<CreateNoteState>(CreateNoteState.Create)
    val state = _state.asStateFlow()

    private val viewModelScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default,
    )

    fun onAction(action: CreateNoteAction) {
        when (action) {
            is CreateNoteAction.CreateNote -> createNote(action.note)
            is CreateNoteAction.UpdateNoteContent -> updateNoteContent(action.note)
            is CreateNoteAction.LoadNoteById -> loadNoteById(action.id)
        }
    }

    private fun createNote(note: NoteUio) {
        viewModelScope.launch(createNoteModule.dispatcherProvider.default) {
            _state.emit(CreateNoteState.Loading)
            createNoteModule.createNoteUseCase(note.toNote())
                .onSuccess { note ->
                    _state.emit(CreateNoteState.Details(CreateNoteContent(note.toNoteUio())))
                }.onFailure { e ->
                    _state.emit(CreateNoteState.Error(e.message))
                }
        }
    }

    private fun updateNoteContent(note: NoteUio) {
        viewModelScope.launch(createNoteModule.dispatcherProvider.default) {
            val current = (_state.value as CreateNoteState.Details).content
            _state.emit(CreateNoteState.Details(current.copy(note = note)))
        }
    }

    private fun loadNoteById(id: Long) {
        viewModelScope.launch(createNoteModule.dispatcherProvider.default) {
            _state.emit(CreateNoteState.Loading)
            createNoteModule.getNoteByIdUseCase(id)
                .onSuccess { note ->
                    _state.emit(CreateNoteState.Details(CreateNoteContent(note?.toNoteUio())))
                }.onFailure { e ->
                    _state.emit(CreateNoteState.Error(e.message))
                }
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }
}
