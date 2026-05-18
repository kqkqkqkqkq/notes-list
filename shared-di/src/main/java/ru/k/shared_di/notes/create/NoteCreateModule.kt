package ru.k.shared_di.notes.create

import com.example.domain_notes.usecases.CreateNoteUseCase
import ru.k.shared_di.notes.navigation.NoteCreateNavigationEvent
import ru.koroutines.provider.DispatcherProvider

interface NoteCreateModule {
    val createNoteUseCase: CreateNoteUseCase
    val dispatcherProvider: DispatcherProvider
    val navigation: NoteCreateNavigationEvent
}

internal fun NoteCreateModule(
    dependencies: NoteCreateModuleDependencies,
) = object : NoteCreateModule {
    override val createNoteUseCase: CreateNoteUseCase
        get() = CreateNoteUseCase(dependencies.noteRepository)
    override val dispatcherProvider = dependencies.dispatcherProvider
    override val navigation = dependencies.navigation
}