package ru.k.data_notes.mapper

import ru.k.data_notes.source.models.NoteDso
import com.example.domain_notes.models.Note
import ru.k.database_notes.entities.NoteDbo

fun NoteDbo.toNoteDso() = NoteDso(
    id = id.toInt(),
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)

fun NoteDso.toNoteDbo() = NoteDbo(
    id = id.toLong(),
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)

fun Note.toNoteDso() = NoteDso(
    id = id,
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)

fun NoteDso.toNote() = Note(
    id = id,
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)
