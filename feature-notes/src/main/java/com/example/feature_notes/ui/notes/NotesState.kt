package com.example.feature_notes.ui.notes

sealed class NotesState {
    object Initial : NotesState()
    object Loading : NotesState()
    data class Error(val message: String?) : NotesState()
    data class Content(val content: NotesContent) : NotesState()
}

fun NotesState.content(): NotesContent {
    require(this is NotesState.Content) { "State is not Content, current state: $this" }
    return this.content
}
