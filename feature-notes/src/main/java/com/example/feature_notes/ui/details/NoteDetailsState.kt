package com.example.feature_notes.ui.details

sealed class NoteDetailsState {
    object Initial : NoteDetailsState()
    object Loading : NoteDetailsState()
    data class Content(val content: NoteDetailsContent) : NoteDetailsState()
    data class Error(val message: String?) : NoteDetailsState()
}
