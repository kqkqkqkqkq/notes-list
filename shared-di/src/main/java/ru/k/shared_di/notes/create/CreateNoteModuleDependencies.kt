package ru.k.shared_di.notes.create

import com.example.domain_notes.NoteRepository
import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent
import ru.koroutines.provider.DispatcherProvider

interface CreateNoteModuleDependencies {
    val noteRepository: NoteRepository
    val dispatcherProvider: DispatcherProvider
    val navigation: CreateNoteNavigationEvent
}

fun CreateNoteModuleDependencies(
    noteRepository: NoteRepository,
    dispatcherProvider: DispatcherProvider,
    createNoteNavigationEvent: CreateNoteNavigationEvent,
) = object : CreateNoteModuleDependencies {
    override val noteRepository: NoteRepository
        get() = noteRepository
    override val dispatcherProvider = dispatcherProvider
    override val navigation = createNoteNavigationEvent
}
