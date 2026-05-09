package ru.k.shared_di.data

import com.example.domain_notes.NoteRepository
import ru.k.data_notes.NoteRepositoryImpl


interface DataModule {
    val repository: NoteRepository
}

fun DataModule(
    dependencies: DataModuleDependencies,
) = object : DataModule {
    override val repository =
        NoteRepositoryImpl(dependencies.dataSource, dependencies.dispatcherProvider)
}
