package ru.k.shared_di.notes.navigation

interface NotesNavigator {
    val createNotesNavigationEvent: CreateNoteNavigationEvent
    val notesNavigationEvent: NotesNavigationEvent
}
