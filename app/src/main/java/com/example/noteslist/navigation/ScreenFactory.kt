package com.example.noteslist.navigation

import com.example.feature_notes.ui.create.NoteCreateFragment
import com.example.feature_notes.ui.details.NoteDetailsFragment
import com.example.feature_notes.ui.notes.NotesFragment
import com.github.terrakok.cicerone.androidx.FragmentScreen

object ScreenFactory {

    fun notesScreen() = FragmentScreen {
        NotesFragment.newInstance()
    }

    fun noteDetailsScreen(id: Long?) = FragmentScreen {
        NoteDetailsFragment.newInstance(id)
    }

    fun noteCreateScreen() = FragmentScreen {
        NoteCreateFragment.newInstance()
    }
}
