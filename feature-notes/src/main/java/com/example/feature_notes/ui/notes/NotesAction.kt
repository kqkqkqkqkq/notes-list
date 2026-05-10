package com.example.feature_notes.ui.notes

import com.example.feature_notes.models.NoteUio

sealed interface NotesAction {
    object NavigateToCreate : NotesAction
    data class NavigateToDetails(val note: NoteUio? = null) : NotesAction
    data class GetNotesSplitByDate(val chunkSize: Int) : NotesAction
    data class UpdateNotePin(val note: NoteUio) : NotesAction
    data class UpdateNoteRead(val note: NoteUio) : NotesAction
    data class SearchNotes(val query: String) : NotesAction
    data class DeleteNote(val note: NoteUio): NotesAction
}
