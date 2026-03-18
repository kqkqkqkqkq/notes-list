package com.example.noteslist.core.notes

import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.domain.notes.models.Note
import com.example.noteslist.mock.notes.NotesMock
import com.example.noteslist.utils.mapper.note.toNote
import com.example.noteslist.utils.mapper.note.toNoteDbo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LocalNoteRepository : NoteRepository {
    override suspend fun getNotes(): Result<List<Note>> = runCatching {
        withContext(Dispatchers.IO) {
            NotesMock.notes.map { it.toNote() }
        }
    }

    override suspend fun insertNote(note: Note): Result<Note> {
        TODO("Not yet implemented")
    }

    override suspend fun deleteNote(note: Note): Result<Note> {
        TODO("Not yet implemented")
    }

    override suspend fun updateNote(note: Note): Result<Note> = runCatching {
        withContext(Dispatchers.IO) {
            val index = NotesMock.notes.indexOfFirst { it.id == note.id }
            require(index != -1) { "Note with id ${note.id} not found" }
            NotesMock.notes[index] = note.toNoteDbo()
            note
        }
    }
}