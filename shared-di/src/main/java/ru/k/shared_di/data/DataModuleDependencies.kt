package ru.k.shared_di.data

import ru.k.data_notes.source.NoteDataSource
import ru.k.data_notes.source.local.LocalNoteDataSource
import ru.k.database_notes.NoteDatabase
import ru.koroutines.provider.DispatcherProvider

interface DataModuleDependencies {
    val dataSource: NoteDataSource
    val dispatcherProvider: DispatcherProvider
}

fun DataModuleDependencies(
    noteDatabase: NoteDatabase,
    dispatcherProvider: DispatcherProvider,
) = object : DataModuleDependencies {
    override val dataSource by lazy { LocalNoteDataSource(noteDatabase) }
    override val dispatcherProvider = dispatcherProvider
}
