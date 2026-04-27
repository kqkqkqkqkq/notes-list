package com.example.feature_notes.list.mapper

import com.example.domain_notes.models.NoteListViewType
import com.example.feature_notes.list.models.NoteListViewTypeUio

fun List<NoteListViewTypeUio>.mapToNoteListViewType() = this.map {
    when (it) {
        is NoteListViewTypeUio.NoteStack -> NoteListViewType.NoteStack(it.notes.map { note -> note.toNote() })
        is NoteListViewTypeUio.SingleNote -> NoteListViewType.SingleNote(it.note.toNote())
        is NoteListViewTypeUio.Date -> NoteListViewType.Date(it.date)
    }
}

fun List<NoteListViewType>.mapToNoteListViewTypeUio() = this.map {
    when (it) {
        is NoteListViewType.NoteStack -> NoteListViewTypeUio.NoteStack(it.notes.map { note -> note.toNoteUio() })
        is NoteListViewType.SingleNote -> NoteListViewTypeUio.SingleNote(it.note.toNoteUio())
        is NoteListViewType.Date -> NoteListViewTypeUio.Date(it.date)
    }
}
