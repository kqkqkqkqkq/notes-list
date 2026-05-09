package com.example.noteslist.navigation

import com.github.terrakok.cicerone.Router
import ru.k.shared_di.notes.navigation.NoteCreateNavigationEvent
import ru.k.shared_di.notes.navigation.NoteDetailsNavigationEvent
import ru.k.shared_di.notes.navigation.NotesNavigationEvent
import ru.k.shared_di.notes.navigation.NotesNavigator

fun NotesNavigator(router: Router) = object : NotesNavigator {
    override val noteDetailsNavigationEvent = object : NoteDetailsNavigationEvent {
        override fun onNavigateBack() {
            router.backTo(ScreenFactory.notesScreen())
        }
    }

    override val noteCreateNavigationEvent = object : NoteCreateNavigationEvent {
        override fun onNavigateBack() {
            router.backTo(ScreenFactory.notesScreen())
        }
    }

    override val notesNavigationEvent = object : NotesNavigationEvent {
        override fun navigateToCreate(id: Long?) {
            router.navigateTo(ScreenFactory.noteDetailsScreen(id))
        }

        override fun navigateToCreate() {
            router.navigateTo(ScreenFactory.noteCreateScreen())
        }
    }
}
