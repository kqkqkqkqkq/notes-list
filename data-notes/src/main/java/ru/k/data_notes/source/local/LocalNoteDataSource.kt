package ru.k.data_notes.source.local

import ru.k.data_notes.mapper.toNoteDbo
import ru.k.data_notes.mapper.toNoteDso
import ru.k.data_notes.source.NoteDataSource
import ru.k.data_notes.source.models.NoteDso
import ru.k.database_notes.NoteDatabase

class LocalNoteDataSource(
    private val noteDatabase: NoteDatabase,
) : NoteDataSource {
    override suspend fun getNotes(): List<NoteDso> {
        return noteDatabase.noteDao.getAll().map { it.toNoteDso() }
    }

    override suspend fun insertNote(note: NoteDso): NoteDso {
        val dbo = note.toNoteDbo()
        val id = noteDatabase.noteDao.insert(dbo.copy(id = 0))
        return dbo.copy(id = id).toNoteDso()
    }

    override suspend fun updateNote(note: NoteDso): NoteDso {
        val dbo = note.toNoteDbo()
        noteDatabase.noteDao.update(dbo)
        return dbo.toNoteDso()
    }

    override suspend fun deleteNote(note: NoteDso): NoteDso {
        val dbo = note.toNoteDbo()
        noteDatabase.noteDao.delete(dbo)
        return dbo.toNoteDso()
    }
}
