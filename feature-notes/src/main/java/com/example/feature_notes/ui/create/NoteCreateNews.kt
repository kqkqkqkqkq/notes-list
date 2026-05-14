package com.example.feature_notes.ui.create

sealed interface NoteCreateNews {

    data class ShowErrorSnackbar(val message: String) : NoteCreateNews
}
