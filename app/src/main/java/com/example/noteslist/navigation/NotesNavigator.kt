package com.example.noteslist.navigation

import com.github.terrakok.cicerone.Router
import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent
import ru.k.shared_di.notes.navigation.NotesNavigationEvent
import ru.k.shared_di.notes.navigation.NotesNavigator

fun NotesNavigator(router: Router) = object : NotesNavigator {
    override val createNotesNavigationEvent = object : CreateNoteNavigationEvent {
        override fun onNavigateBack() {
            router.backTo(ScreenFactory.notesScreen())
        }
    }
    override val notesNavigationEvent = object : NotesNavigationEvent {
        override fun navigateToCreate(id: Long?) {
            router.navigateTo(ScreenFactory.createNoteScreen(id))
        }
    }
}
