package com.example.shared_note_stack_view

interface NoteStackClick {
    fun onNoteClickListener(position: Int, isRead: Boolean)
    fun onPinClickListener(position: Int, isPinned: Boolean)
    fun onLongPressListener(position: Int)
}
