package com.example.domain_notes

import com.example.domain_notes.models.Note

interface NoteRepository {
    suspend fun getNotes(): List<Note>
    suspend fun insertNote(note: Note): Note
    suspend fun deleteNote(note: Note): Note
    suspend fun updateNote(note: Note): Note
    suspend fun getNoteById(id: Long): Note?
}
