package com.example.noteslist.feature.models

sealed class NoteListViewTypeUio {
    data class SingleNote(val note: NoteUio) : NoteListViewTypeUio()
    data class NoteStack(val notes: List<NoteUio>) : NoteListViewTypeUio()
}
