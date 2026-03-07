package com.example.noteslist.shared.ui.components.stack

import android.view.ViewGroup
import com.example.noteslist.shared.ui.components.note.NoteView

interface NoteStackAdapter {
    fun getItemCount(): Int
    fun onCreateView(parent: ViewGroup, position: Int): NoteView
}
