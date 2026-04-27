package ru.k.data_notes.source.local

import android.util.Log
import ru.k.data_notes.mapper.toNoteDbo
import ru.k.data_notes.mapper.toNoteDso
import ru.k.data_notes.source.NoteDataSource
import ru.k.data_notes.source.models.NoteDso
import ru.k.database_notes.NoteDatabase

class LocalNoteDataSource(
    private val noteDatabase: NoteDatabase,
) : NoteDataSource {
    override suspend fun getNotes(): List<NoteDso> {
        Log.i("LocalNoteDataSource", "get notes")
        return noteDatabase.noteDao.getAll().map { it.toNoteDso() }
    }

    override suspend fun insertNote(note: NoteDso): NoteDso {
        val dbo = note.toNoteDbo()
        val id = noteDatabase.noteDao.insert(dbo.copy(id = 0))
        Log.i("LocalNoteDataSource", "create $dbo")
        return dbo.copy(id = id).toNoteDso()
    }

    override suspend fun updateNote(note: NoteDso): NoteDso {
        val dbo = note.toNoteDbo()
        noteDatabase.noteDao.update(dbo)
        Log.i("LocalNoteDataSource", "update $dbo")
        return dbo.toNoteDso()
    }

    override suspend fun getNoteById(id: Int): NoteDso? {
        val note = noteDatabase.noteDao.findById(id.toLong())?.toNoteDso()
        Log.i("LocalNoteDataSource", "getById $note")
        return note
    }

    override suspend fun deleteNote(note: NoteDso): NoteDso {
        val dbo = note.toNoteDbo()
        noteDatabase.noteDao.delete(dbo)
        Log.i("LocalNoteDataSource", "delete $dbo")
        return dbo.toNoteDso()
    }
}
