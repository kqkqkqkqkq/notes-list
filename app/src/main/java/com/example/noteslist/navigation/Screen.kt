package com.example.noteslist.navigation

import com.example.feature_create_note.CreateNoteFragment
import com.example.feature_notes.NotesFragment
import com.example.feature_notes.models.NoteUio
import com.example.noteslist.App
import com.github.terrakok.cicerone.androidx.FragmentScreen

object Screen {

    fun notesScreen() = FragmentScreen {
        NotesFragment.newInstance(App.appModule.appComponent.notesComponent)
    }

    fun createNoteScreen(note: NoteUio?) = FragmentScreen {
        CreateNoteFragment.newInstance(note)
    }
}
