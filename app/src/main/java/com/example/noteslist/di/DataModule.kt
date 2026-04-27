package com.example.noteslist.di

import ru.k.data_notes.NoteRepositoryImpl
import com.example.domain_notes.NoteRepository


interface DataModule {
    val repository: NoteRepository
}

fun DataModule(
    dependencies: DataModuleDependencies,
) = object : DataModule {
    override val repository =
        NoteRepositoryImpl(dependencies.dataSource, dependencies.dispatcherProvider)
}
