package com.example.noteslist.domain.notes

import com.example.noteslist.domain.notes.models.Note

interface NoteRepository {
    suspend fun getNotes(): List<Note>
    suspend fun insertNote(note: Note): Note
    suspend fun deleteNote(note: Note): Note
    suspend fun updateNote(note: Note): Note
}
