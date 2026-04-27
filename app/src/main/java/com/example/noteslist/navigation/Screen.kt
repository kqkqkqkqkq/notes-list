package com.example.noteslist.navigation

import com.example.feature_notes.create.CreateNoteFragment
import com.example.feature_notes.list.NotesFragment
import com.example.feature_notes.models.NoteUio
import com.example.noteslist.R
import com.github.terrakok.cicerone.androidx.FragmentScreen

object Screen {

    fun notesScreen() = FragmentScreen {
        NotesFragment.newInstance()
    }

    fun createNoteScreen(noteId: Int?) = FragmentScreen {
        CreateNoteFragment.newInstance(noteId)
    }
}
