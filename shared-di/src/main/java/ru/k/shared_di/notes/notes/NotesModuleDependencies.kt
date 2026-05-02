package ru.k.shared_di.notes.notes

import com.example.domain_notes.NoteRepository
import ru.k.shared_di.notes.navigation.NotesNavigationEvent

interface NotesModuleDependencies {
    val noteRepository: NoteRepository
    val navigation: NotesNavigationEvent
}

fun NotesModuleDependencies(
    noteRepository: NoteRepository,
    navigation: NotesNavigationEvent,
) = object : NotesModuleDependencies {
    override val noteRepository = noteRepository
    override val navigation = navigation
}
