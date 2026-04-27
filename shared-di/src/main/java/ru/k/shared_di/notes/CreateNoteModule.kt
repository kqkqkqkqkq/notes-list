package ru.k.shared_di.notes

import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent
import ru.k.shared_di.notes.navigation.NotesNavigationEvent

interface CreateNoteModule {
    val navigation: CreateNoteNavigationEvent
}

fun CreateNoteModule(
    dependencies: CreateNoteModuleDependencies
) = object : CreateNoteModule {
    override val navigation: CreateNoteNavigationEvent
        get() = dependencies.navigation

}
