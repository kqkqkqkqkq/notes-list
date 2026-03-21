package com.example.noteslist.data.notes

import com.example.noteslist.data.notes.source.NoteDataSource
import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.domain.notes.models.Note
import com.example.noteslist.utils.provider.DispatcherProvider
import kotlinx.coroutines.withContext

class NoteRepositoryImpl(
    private val dataSource: NoteDataSource,
    private val dispatcherProvider: DispatcherProvider,
) : NoteRepository {
    override suspend fun getNotes(): List<Note> = withContext(dispatcherProvider.io) {
        dataSource.getNotes()
    }

    override suspend fun insertNote(note: Note) = withContext(dispatcherProvider.io) {
        dataSource.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) = withContext(dispatcherProvider.io) {
        dataSource.deleteNote(note)
    }

    override suspend fun updateNote(note: Note) = withContext(dispatcherProvider.io) {
        dataSource.updateNote(note)
    }
}
