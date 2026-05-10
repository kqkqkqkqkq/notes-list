package com.example.feature_notes.ui.create

sealed interface NoteCreateEvent {

    sealed interface NoteCreateUiEvent : NoteCreateEvent {

        object StartClicked : NoteCreateUiEvent

        object StopClicked : NoteCreateUiEvent

        object ResetClicked : NoteCreateUiEvent
    }

    sealed interface NoteCreateCommandResultEvent : NoteCreateEvent {

        object CounterTick : NoteCreateCommandResultEvent
    }
}
