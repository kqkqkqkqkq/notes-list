package com.example.feature_notes.ui.details

interface NoteDetailsAction {
    data class LoadNoteDetailsById(val id: Long) : NoteDetailsAction
}
