package ru.k.shared_di.data.note

import com.example.domain_notes.NoteRepository
import ru.k.data_notes.NoteRepositoryImpl


interface NoteDataModule {
    val noteRepository: NoteRepository
}

internal fun NoteDataModule(
    dependencies: NoteDataModuleDependencies,
) = object : NoteDataModule {
    override val noteRepository =
        NoteRepositoryImpl(dependencies.noteDataSource, dependencies.dispatcherProvider)
}
