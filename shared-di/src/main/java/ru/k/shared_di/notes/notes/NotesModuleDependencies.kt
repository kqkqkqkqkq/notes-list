package ru.k.shared_di.notes.notes

import com.example.domain_notes.NoteRepository
import ru.k.shared_di.notes.navigation.NotesNavigationEvent
import ru.koroutines.provider.DispatcherProvider

internal interface NotesModuleDependencies {
    val noteRepository: NoteRepository
    val dispatcherProvider: DispatcherProvider
    val navigation: NotesNavigationEvent
}

internal fun NotesModuleDependencies(
    noteRepository: NoteRepository,
    dispatcherProvider: DispatcherProvider,
    navigation: NotesNavigationEvent,
) = object : NotesModuleDependencies {
    override val noteRepository = noteRepository
    override val dispatcherProvider = dispatcherProvider
    override val navigation = navigation
}
