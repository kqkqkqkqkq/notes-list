package com.example.noteslist.shared.ui.components.stack

interface NoteStackClick {
    fun onNoteClickListener(position: Int, isRead: Boolean)
    fun onPinClickListener(position: Int, isPinned: Boolean)
}
