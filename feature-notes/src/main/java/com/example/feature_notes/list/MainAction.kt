package com.example.feature_notes.list

import com.example.feature_notes.list.models.NoteUio

sealed interface MainAction {
    data class NavigateToCreate(val note: NoteUio? = null) :MainAction
    data class GetNotesSplitByDate(val chunkSize: Int) : MainAction
    data class UpdateNote(val note: NoteUio) : MainAction
}
