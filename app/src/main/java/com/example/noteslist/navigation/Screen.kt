package com.example.noteslist.navigation

import androidx.fragment.app.FragmentFactory
import com.example.feature_create_note.CreateNoteFragment
import com.example.feature_notes.NotesFragment
import com.example.feature_notes.models.NoteUio
import com.github.terrakok.cicerone.androidx.FragmentScreen

object Screen {

    object Notes: FragmentScreen {
        override fun createFragment(factory: FragmentFactory) = NotesFragment.newInstance()
    }

    data class CreateNote(
        val note: NoteUio,
    ) : FragmentScreen {
        override fun createFragment(factory: FragmentFactory) = CreateNoteFragment.newInstance(note)
    }
}
