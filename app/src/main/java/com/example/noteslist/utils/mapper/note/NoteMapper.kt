package com.example.noteslist.utils.mapper.note

import com.example.noteslist.core.notes.entities.NoteDbo
import com.example.noteslist.domain.notes.models.Note
import com.example.noteslist.feature.main.models.NoteUio

fun NoteDbo.toNote() = Note(
    id = id,
    title = title,
    description = description,
    date = date,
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
    date = date,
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
