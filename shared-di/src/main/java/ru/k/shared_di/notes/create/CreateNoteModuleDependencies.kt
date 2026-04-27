package ru.k.shared_di.notes.create

import com.example.domain_notes.NoteRepository
import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent

interface CreateNoteModuleDependencies {
    val noteRepository: NoteRepository
    val navigation: CreateNoteNavigationEvent
}

fun CreateNoteModuleDependencies(
    noteRepository: NoteRepository,
    createNoteNavigationEvent: CreateNoteNavigationEvent,
) = object : CreateNoteModuleDependencies {
    override val noteRepository: NoteRepository
        get() = noteRepository
    override val navigation: CreateNoteNavigationEvent
        get() = createNoteNavigationEvent
}
