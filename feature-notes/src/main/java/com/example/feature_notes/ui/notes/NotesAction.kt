package com.example.feature_notes.ui.notes

import com.example.feature_notes.models.NoteUio

sealed interface NotesAction {
    data class NavigateToCreate(val note: NoteUio? = null) : NotesAction
    data class GetNotesSplitByDate(val chunkSize: Int) : NotesAction
    data class UpdateNote(val note: NoteUio) : NotesAction
    data class SearchNotes(val query: String) : NotesAction
    data class UpdateSearchQuery(val query: String) : NotesAction
    data class SetChunkSize(val chunkSize: Int) : NotesAction
}
