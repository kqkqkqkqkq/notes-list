package ru.k.shared_di.data.note

import ru.k.data_notes.source.NoteDataSource
import ru.k.data_notes.source.local.LocalNoteDataSource
import ru.k.database_notes.NoteDatabase
import ru.koroutines.provider.DispatcherProvider

internal interface NoteDataModuleDependencies {
    val noteDataSource: NoteDataSource
    val dispatcherProvider: DispatcherProvider
}

internal fun NoteDataModuleDependencies(
    noteDatabase: NoteDatabase,
    dispatcherProvider: DispatcherProvider,
) = object : NoteDataModuleDependencies {
    override val noteDataSource by lazy { LocalNoteDataSource(noteDatabase) }
    override val dispatcherProvider = dispatcherProvider
}
