package com.example.feature_notes.ui.create

import com.example.feature_notes.ui.create.state.NoteCreateState
import ru.tinkoff.kotea.core.dsl.DslUpdate

class NoteCreateUpdate :
    DslUpdate<NoteCreateState, NoteCreateEvent, NoteCreateCommand, NoteCreateNews>() {

    override fun DslUpdate<NoteCreateState, NoteCreateEvent, NoteCreateCommand, NoteCreateNews>.NextBuilder.update(
        event: NoteCreateEvent
    ) {
        when (event) {
            is NoteCreateEvent.CommandResult -> handleResult(event)
            is NoteCreateEvent.Ui -> handleUiEvent(event)
        }
    }

    private fun NextBuilder.handleResult(event: NoteCreateEvent.CommandResult) {
        when (event) {
            NoteCreateEvent.CommandResult.CreateNote -> TODO()
        }
    }

    private fun NextBuilder.handleUiEvent(event: NoteCreateEvent.Ui) {
        when (event) {
            NoteCreateEvent.Ui.PressBackButton -> {
                commands(NoteCreateCommand.PressNavigateBackButton)
            }

            NoteCreateEvent.Ui.PressCreateButton -> {
                commands(NoteCreateCommand.PressCreateButton(state.note))
            }

            is NoteCreateEvent.Ui.UpdateTitle -> {
                state{ copy(note = note.copy(title = event.title))}
            }

            is NoteCreateEvent.Ui.UpdateDescription -> {
                state{ copy(note = note.copy(description = event.description))}
            }

            is NoteCreateEvent.Ui.UpdatePin -> {
                state{ copy(note = note.copy(isPinned = event.isPin))}
            }
            is NoteCreateEvent.Ui.UpdateRead -> {
                state{ copy(note = note.copy(isRead = event.isRead))}
            }
        }
    }
}
