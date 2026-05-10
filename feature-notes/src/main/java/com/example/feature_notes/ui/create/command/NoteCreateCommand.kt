package com.example.feature_notes.ui.create.command

sealed interface NoteCreateCommand {

    data class EditTitle(val title: String) : NoteCreateCommand
    data class EditDescription(val description: String) : NoteCreateCommand
    data class EditIsRead(val isRead: Boolean) : NoteCreateCommand
    data class EditIsPin(val isPin: Boolean) : NoteCreateCommand
    object PressCreateButton : NoteCreateCommand
}