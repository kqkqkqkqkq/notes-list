package com.example.feature_notes.ui.create

import com.example.feature_notes.models.NoteUio

sealed interface NoteCreateCommand {

    data class UpdateTitle(val title: String) : NoteCreateCommand
    data class UpdateDescription(val description: String) : NoteCreateCommand
    data class UpdateRead(val isRead: Boolean) : NoteCreateCommand
    data class UpdatePin(val isPin: Boolean) : NoteCreateCommand
    data class PressCreateButton(val note: NoteUio) : NoteCreateCommand
    object PressNavigateBackButton: NoteCreateCommand
}