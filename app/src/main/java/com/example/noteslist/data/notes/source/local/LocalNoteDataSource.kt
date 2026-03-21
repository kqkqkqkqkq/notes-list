package com.example.noteslist.data.notes.source.local

import com.example.noteslist.data.notes.source.NoteDataSource
import com.example.noteslist.domain.notes.models.Note
import com.example.noteslist.mock.notes.NotesMock
import com.example.noteslist.utils.mapper.note.toNote
import com.example.noteslist.utils.mapper.note.toNoteDbo

class LocalNoteDataSource : NoteDataSource {
    override suspend fun getNotes(): List<Note> {
        return NotesMock.notes.map { it.toNote() }
    }

    override suspend fun insertNote(note: Note): Note {
        TODO("Not yet implemented")
    }

    override suspend fun deleteNote(note: Note): Note {
        TODO("Not yet implemented")
    }

    override suspend fun updateNote(note: Note): Note {
        val index = NotesMock.notes.indexOfFirst { it.id == note.id }
        require(index != -1) { "Note with id ${note.id} not found" }
        NotesMock.notes[index] = note.toNoteDbo()
        return note
    }
}
