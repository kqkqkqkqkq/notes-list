package com.example.feature_notes.ui.details

import androidx.lifecycle.ViewModel
import com.example.feature_notes.mapper.toNoteUio
import com.example.feature_notes.models.NoteUio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.k.shared_di.notes.details.NoteDetailsModule

class NoteDetailsViewModel(
    private val noteDetailsModule: NoteDetailsModule,
) : ViewModel() {

    private val _state = MutableStateFlow<NoteDetailsState>(NoteDetailsState.Initial)
    val state = _state.asStateFlow()

    private val viewModelScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default,
    )

    fun onAction(action: NoteDetailsAction) {
        when (action) {
            is NoteDetailsAction.LoadNoteDetailsById -> loadNoteById(action.id)
        }
    }

    // TODO(move to create)
    private fun updateNoteContent(note: NoteUio) {
        viewModelScope.launch(noteDetailsModule.dispatcherProvider.default) {
            val current = (_state.value as NoteDetailsState.Content).content
            _state.emit(NoteDetailsState.Content(current.copy(note = note)))
        }
    }

    private fun loadNoteById(id: Long) {
        viewModelScope.launch(noteDetailsModule.dispatcherProvider.default) {
            _state.emit(NoteDetailsState.Loading)
            noteDetailsModule.getNoteByIdUseCase(id)
                .onSuccess { note ->
                    _state.emit(NoteDetailsState.Content(NoteDetailsContent(note?.toNoteUio())))
                }.onFailure { e ->
                    _state.emit(NoteDetailsState.Error(e.message))
                }
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }
}
