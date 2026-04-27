package com.example.feature_notes.create

sealed class CreateNoteState {
    object Initial : CreateNoteState()
    object Loading : CreateNoteState()
    data class Content(val content: CreateNoteContent) : CreateNoteState()
    data class Error(val message: String?) : CreateNoteState()
}
