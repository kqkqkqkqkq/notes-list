package com.example.noteslist.feature.main

import com.example.noteslist.feature.main.models.NoteUio

sealed interface MainAction {
    data class GetNotesSplitByDate(val chunkSize: Int) : MainAction
    data class UpdateNote(val note: NoteUio) : MainAction
}