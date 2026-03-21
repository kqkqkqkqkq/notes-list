package com.example.noteslist.utils.mapper.note

import com.example.noteslist.data.notes.source.local.entities.NoteDbo
import com.example.noteslist.domain.notes.models.Note
import com.example.noteslist.domain.notes.models.NoteListViewType
import com.example.noteslist.feature.models.NoteListViewTypeUio
import com.example.noteslist.feature.models.NoteUio

fun NoteDbo.toNote() = Note(
    id = id,
    title = title,
    description = description,
    date = date!!, // TODO("fix date")
    isRead = isRead,
    isPinned = isPinned,
)

fun Note.toNoteUio() = NoteUio(
    id = id,
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)

fun NoteUio.toNote() = Note(
    id = id,
    title = title,
    description = description,
    date = date!!, // TODO("fix date")
    isRead = isRead,
    isPinned = isPinned,
)

fun Note.toNoteDbo() = NoteDbo(
    id = id,
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)

fun List<NoteListViewTypeUio>.mapToNoteListViewType() = this.map {
    when (it) {
        is NoteListViewTypeUio.NoteStack -> NoteListViewType.NoteStack(it.notes.map { note -> note.toNote() })
        is NoteListViewTypeUio.SingleNote -> NoteListViewType.SingleNote(it.note.toNote())
    }
}

fun List<NoteListViewType>.mapToNoteListViewTypeUio() = this.map {
    when (it) {
        is NoteListViewType.NoteStack -> NoteListViewTypeUio.NoteStack(it.notes.map { note -> note.toNoteUio() })
        is NoteListViewType.SingleNote -> NoteListViewTypeUio.SingleNote(it.note.toNoteUio())
    }
}