package com.example.noteslist.feature.main

import com.example.noteslist.feature.main.models.NoteUio

sealed interface MainAction {
    object GetNotes : MainAction
    data class UpdateNote(val note: NoteUio) : MainAction
}