package ru.k.shared_di.notes.details

import com.example.domain_notes.NoteRepository
import ru.k.shared_di.notes.navigation.NoteDetailsNavigationEvent
import ru.koroutines.provider.DispatcherProvider

internal interface NoteDetailsModuleDependencies {
    val noteRepository: NoteRepository
    val dispatcherProvider: DispatcherProvider
    val navigation: NoteDetailsNavigationEvent
}

internal fun NoteDetailsModuleDependencies(
    noteRepository: NoteRepository,
    dispatcherProvider: DispatcherProvider,
    noteDetailsNavigationEvent: NoteDetailsNavigationEvent,
) = object : NoteDetailsModuleDependencies {
    override val noteRepository: NoteRepository
        get() = noteRepository
    override val dispatcherProvider = dispatcherProvider
    override val navigation = noteDetailsNavigationEvent
}
