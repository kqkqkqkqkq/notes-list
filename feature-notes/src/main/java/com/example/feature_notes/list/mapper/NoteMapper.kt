package com.example.feature_notes.list.mapper

import com.example.domain_notes.models.Note
import com.example.feature_notes.list.models.NoteUio

fun NoteUio.toNote() = Note(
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
