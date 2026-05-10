package com.example.feature_notes.ui.create

import com.example.feature_notes.ui.create.command.NoteCreateCommand
import com.example.feature_notes.ui.create.state.NoteCreateState
import ru.tinkoff.kotea.core.Next
import ru.tinkoff.kotea.core.Update

class NoteCreateUpdate :
    Update<NoteCreateState, NoteCreateEvent, NoteCreateCommand, NoteCreateNews> {
    override fun update(
        state: NoteCreateState,
        event: NoteCreateEvent
    ): Next<NoteCreateState, NoteCreateCommand, NoteCreateNews> {

        // TODO("when for event")
        return Next(
            state = state.copy()
        )
    }
}
