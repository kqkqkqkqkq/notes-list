package com.example.noteslist.domain.notes.models

sealed class NoteListViewType {
    data class SingleNote(val note: Note) : NoteListViewType()
    data class NoteStack(val notes: List<Note>) : NoteListViewType()
}
