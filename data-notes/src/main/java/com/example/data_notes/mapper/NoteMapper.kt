package com.example.data_notes.mapper

import com.example.data_notes.source.local.entities.NoteDbo
import com.example.data_notes.source.models.NoteDso
import com.example.domain_notes.models.Note

fun NoteDbo.toNoteDso() = NoteDso(
    id = id,
    title = title,
    description = description,
    date = date,
    isRead = isRead,
    isPinned = isPinned,
)

fun NoteDso.toNoteDbo() = NoteDbo(
    id = id,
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
