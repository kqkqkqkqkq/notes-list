package com.example.feature_notes.list.models

import kotlinx.datetime.LocalDate

sealed class NoteListViewTypeUio {
    data class Date(val date: LocalDate) : NoteListViewTypeUio()
    data class SingleNote(val note: NoteUio) : NoteListViewTypeUio()
    data class NoteStack(val notes: List<NoteUio>) : NoteListViewTypeUio()
}
