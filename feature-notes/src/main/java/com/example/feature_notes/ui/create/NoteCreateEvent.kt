package com.example.feature_notes.ui.create

sealed interface NoteCreateEvent {

    sealed interface Ui : NoteCreateEvent {

        data class UpdateTitle(val title: String) : Ui
        data class UpdateDescription(val description: String) : Ui
        data class UpdateRead(val isRead: Boolean) : Ui
        data class UpdatePin(val isPin: Boolean) : Ui
        object PressCreateButton : Ui
        object PressBackButton : Ui
    }

    sealed interface CommandResult : NoteCreateEvent {

        object CreateNote: CommandResult
    }
}
