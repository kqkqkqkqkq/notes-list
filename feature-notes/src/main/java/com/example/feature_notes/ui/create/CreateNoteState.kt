package com.example.feature_notes.ui.create

sealed class CreateNoteState {
    object Loading : CreateNoteState()
    object Create : CreateNoteState()
    data class Details(val content: CreateNoteContent) : CreateNoteState()
    data class Error(val message: String?) : CreateNoteState()
}
