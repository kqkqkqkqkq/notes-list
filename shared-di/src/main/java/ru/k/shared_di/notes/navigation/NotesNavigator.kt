package ru.k.shared_di.notes.navigation

interface NotesNavigator {
    val notesNavigationEvent: NotesNavigationEvent
    val noteDetailsNavigationEvent: NoteDetailsNavigationEvent
    val noteCreateNavigationEvent: NoteCreateNavigationEvent
}
