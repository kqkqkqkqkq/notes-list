package ru.k.shared_di.notes.details

import com.example.domain_notes.usecases.GetNoteByIdUseCase
import ru.k.shared_di.notes.navigation.NoteDetailsNavigationEvent
import ru.koroutines.provider.DispatcherProvider

interface NoteDetailsModule {
    val getNoteByIdUseCase: GetNoteByIdUseCase
    val dispatcherProvider: DispatcherProvider
    val navigation: NoteDetailsNavigationEvent
}

internal fun NoteDetailsModule(
    dependencies: NoteDetailsModuleDependencies,
) = object : NoteDetailsModule {
    override val getNoteByIdUseCase: GetNoteByIdUseCase
        get() = GetNoteByIdUseCase(dependencies.noteRepository)
    override val dispatcherProvider = dependencies.dispatcherProvider
    override val navigation = dependencies.navigation
}
