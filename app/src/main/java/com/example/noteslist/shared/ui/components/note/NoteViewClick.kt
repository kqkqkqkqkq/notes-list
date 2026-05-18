package com.example.noteslist.shared.ui.components.note

interface NoteViewClick {
    fun onNoteRead(isRead: Boolean)
    fun onPin(isPinned: Boolean)
}
