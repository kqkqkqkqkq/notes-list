package com.example.noteslist.navigation

import com.example.feature_notes.create.CreateNoteFragment
import com.example.feature_notes.list.NotesFragment
import com.example.feature_notes.list.models.NoteUio
import com.example.noteslist.App
import com.github.terrakok.cicerone.androidx.FragmentScreen

object Screen {

    fun notesScreen() = FragmentScreen {
        NotesFragment.newInstance(App.appComponent.appComponentModule.notesModule)
    }

    fun createNoteScreen(note: NoteUio?) = FragmentScreen {
        CreateNoteFragment.newInstance(note)
    }
}
