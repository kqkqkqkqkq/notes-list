package ru.k.data_notes

import ru.k.data_notes.source.NoteDataSource
import ru.k.data_notes.mapper.toNote
import ru.k.data_notes.mapper.toNoteDso
import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import com.example.shared_coroutines.provider.DispatcherProvider
import kotlinx.coroutines.withContext

class NoteRepositoryImpl(
    private val dataSource: NoteDataSource,
    private val dispatcherProvider: DispatcherProvider,
) : NoteRepository {
    override suspend fun getNotes(): List<Note> = withContext(dispatcherProvider.io) {
        dataSource.getNotes().map { it.toNote() }
    }

    override suspend fun insertNote(note: Note) = withContext(dispatcherProvider.io) {
        dataSource.insertNote(note.toNoteDso()).toNote()
    }

    override suspend fun deleteNote(note: Note) = withContext(dispatcherProvider.io) {
        dataSource.deleteNote(note.toNoteDso()).toNote()
    }

    override suspend fun updateNote(note: Note) = withContext(dispatcherProvider.io) {
        dataSource.updateNote(note.toNoteDso()).toNote()
    }

    override suspend fun getNoteById(id: Long): Note? = withContext(dispatcherProvider.io) {
        dataSource.getNoteById(id)?.toNote()
    }
}
