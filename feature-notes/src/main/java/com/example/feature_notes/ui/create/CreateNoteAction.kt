package com.example.feature_notes.ui.create

import com.example.feature_notes.models.NoteUio

interface CreateNoteAction {
    data class CreateNote(val note: NoteUio): CreateNoteAction
    data class LoadNoteById(val id: Long): CreateNoteAction
    data class UpdateNoteContent(val note: NoteUio): CreateNoteAction
}
