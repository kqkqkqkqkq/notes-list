package ru.k.shared_di.data

import com.example.shared_coroutines.provider.DispatcherProvider
import ru.k.data_notes.source.NoteDataSource
import ru.k.data_notes.source.local.LocalNoteDataSource
import ru.k.database_notes.NoteDatabase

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
