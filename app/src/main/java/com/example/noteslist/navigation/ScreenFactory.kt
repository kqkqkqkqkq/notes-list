package com.example.noteslist.navigation

import com.example.feature_notes.ui.create.CreateNoteFragment
import com.example.feature_notes.ui.notes.NotesFragment
import com.github.terrakok.cicerone.androidx.FragmentScreen

object ScreenFactory {

    fun notesScreen() = FragmentScreen {
        NotesFragment.newInstance()
    }

    fun createNoteScreen(id: Long?) = FragmentScreen {
        CreateNoteFragment.newInstance(id)
    }
}
