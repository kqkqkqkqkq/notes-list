package com.example.noteslist.di

import com.example.noteslist.data.notes.NoteRepositoryImpl
import com.example.noteslist.domain.notes.NoteRepository

interface DataModule {
    val repository: NoteRepository
}

fun DataModule(
    dependencies: DataModuleDependencies,
) = object : DataModule {
    override val repository = NoteRepositoryImpl(dependencies.dataSource, dependencies.dispatcherProvider)
}
