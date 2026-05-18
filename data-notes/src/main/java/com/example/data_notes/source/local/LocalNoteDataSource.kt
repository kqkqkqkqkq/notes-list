package com.example.data_notes.source.local

import com.example.data_notes.mock.NotesMock
import com.example.data_notes.source.NoteDataSource
import com.example.data_notes.mapper.toNoteDbo
import com.example.data_notes.mapper.toNoteDso
import com.example.data_notes.source.models.NoteDso

class LocalNoteDataSource : NoteDataSource {
    override suspend fun getNotes(): List<NoteDso> {
        return NotesMock.notes.map { it.toNoteDso() }
    }

    override suspend fun insertNote(note: NoteDso): NoteDso {
        val notes = NotesMock.notes.map { it.id }
        val generatedId = notes.max() + 1
        val noteToAdd = note.toNoteDbo().copy(id = generatedId)
        NotesMock.notes.add(noteToAdd)
        return noteToAdd.toNoteDso()
    }

    override suspend fun deleteNote(note: NoteDso): NoteDso {
        val noteToRemove = note.toNoteDbo()
        NotesMock.notes.remove(noteToRemove)
        return noteToRemove.toNoteDso()
    }

    override suspend fun updateNote(note: NoteDso): NoteDso {
        val index = NotesMock.notes.indexOfFirst { it.id == note.id }
        require(index != -1) { "Note with id ${note.id} not found" }
        NotesMock.notes[index] = note.toNoteDbo()
        return note
    }
}
