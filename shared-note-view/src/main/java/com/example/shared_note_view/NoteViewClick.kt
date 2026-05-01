package com.example.shared_note_view

interface NoteViewClick {
    fun onNoteRead(isRead: Boolean)
    fun onPin(isPinned: Boolean)
    fun onLongPress()
}
