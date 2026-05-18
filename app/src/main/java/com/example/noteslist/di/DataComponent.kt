package com.example.noteslist.di

import com.example.data_notes.NoteRepositoryImpl
import com.example.domain_notes.NoteRepository


interface DataComponent {
    val repository: NoteRepository
}

fun dataComponent(
    dependencies: DataComponentDependencies,
) = object : DataComponent {
    override val repository =
        NoteRepositoryImpl(dependencies.dataSource, dependencies.dispatcherProvider)
}
