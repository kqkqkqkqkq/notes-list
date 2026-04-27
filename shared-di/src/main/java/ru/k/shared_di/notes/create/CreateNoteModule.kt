package ru.k.shared_di.notes.create

import com.example.domain_notes.usecases.CreateNoteUseCase
import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent

interface CreateNoteModule {
    val createNoteUseCase: CreateNoteUseCase
    val navigation: CreateNoteNavigationEvent
}

fun CreateNoteModule(
    dependencies: CreateNoteModuleDependencies,
) = object : CreateNoteModule {
    override val createNoteUseCase: CreateNoteUseCase
        get() = CreateNoteUseCase(dependencies.noteRepository)
    override val navigation: CreateNoteNavigationEvent
        get() = dependencies.navigation

}
