package com.example.feature_notes.models

import kotlinx.datetime.LocalDate

sealed class NoteListViewTypeUio {
    data class Date(val date: LocalDate) : NoteListViewTypeUio()
    data class SingleNote(val note: NoteUio) : NoteListViewTypeUio()
    data class NoteStack(val notes: List<NoteUio>) : NoteListViewTypeUio()
}

fun NoteListViewTypeUio.update(updatedNote: NoteUio) = when (this) {
    is NoteListViewTypeUio.NoteStack -> copy(
        notes = notes.map { note -> if (note.id == updatedNote.id) updatedNote else note }
    )
    is NoteListViewTypeUio.SingleNote -> copy(
        note = if (note.id == updatedNote.id) updatedNote else note
    )
    is NoteListViewTypeUio.Date -> this
}
