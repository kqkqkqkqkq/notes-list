package ru.k.shared_di.notes.create

import com.example.domain_notes.NoteRepository
import ru.k.shared_di.notes.navigation.NoteCreateNavigationEvent
import ru.koroutines.provider.DispatcherProvider

internal interface NoteCreateModuleDependencies {
    val noteRepository: NoteRepository
    val dispatcherProvider: DispatcherProvider
    val navigation: NoteCreateNavigationEvent
}

internal fun NoteCreateModuleDependencies(
    noteRepository: NoteRepository,
    dispatcherProvider: DispatcherProvider,
    noteCreateNavigationEvent: NoteCreateNavigationEvent,
) = object : NoteCreateModuleDependencies {
    override val noteRepository: NoteRepository
        get() = noteRepository
    override val dispatcherProvider = dispatcherProvider
    override val navigation = noteCreateNavigationEvent
}