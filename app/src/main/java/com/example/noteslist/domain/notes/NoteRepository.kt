package com.example.noteslist.domain.notes

import com.example.noteslist.domain.notes.models.Note

interface NoteRepository {
    suspend fun getNotes(): Result<List<Note>>
    suspend fun insertNote(note: Note): Result<Note>
    suspend fun deleteNote(note: Note): Result<Note>
    suspend fun updateNote(note: Note): Result<Note>
}