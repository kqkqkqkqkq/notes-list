package com.example.data_notes.source

import com.example.data_notes.source.models.NoteDso

interface NoteDataSource {
    suspend fun getNotes(): List<NoteDso>
    suspend fun insertNote(note: NoteDso): NoteDso
    suspend fun deleteNote(note: NoteDso): NoteDso
    suspend fun updateNote(note: NoteDso): NoteDso
}
