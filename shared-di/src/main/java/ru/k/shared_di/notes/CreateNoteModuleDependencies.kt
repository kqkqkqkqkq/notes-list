package ru.k.shared_di.notes

import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent
import ru.k.shared_di.notes.navigation.NotesNavigationEvent

interface CreateNoteModuleDependencies {
    val navigation: CreateNoteNavigationEvent
}

fun CreateNoteModuleDependencies(
    createNoteNavigationEvent: CreateNoteNavigationEvent
) = object : CreateNoteModuleDependencies {
    override val navigation: CreateNoteNavigationEvent
        get() = createNoteNavigationEvent

}
