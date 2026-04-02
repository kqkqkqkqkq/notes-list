package com.example.domain_notes.models

import kotlinx.datetime.LocalDate

sealed class NoteListViewType {
    // TODO(push date to chunks)
    data class Date(val date: LocalDate): NoteListViewType()
    data class SingleNote(val note: Note) : NoteListViewType()
    data class NoteStack(val notes: List<Note>) : NoteListViewType()
}
