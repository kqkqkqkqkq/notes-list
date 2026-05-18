package com.example.shared_note_stack_view

import android.view.ViewGroup
import com.example.shared_note_view.NoteView

interface NoteStackAdapter {
    fun getItemCount(): Int
    fun onCreateView(parent: ViewGroup, position: Int): NoteView
}
