package com.example.feature_notes.ui.create.command

import com.example.feature_notes.ui.create.NoteCreateEvent
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import ru.tinkoff.kotea.core.CommandsFlowHandler

@OptIn(ExperimentalCoroutinesApi::class)
class NoteCreateCommandsFlowHandler :
    CommandsFlowHandler<NoteCreateCommand, NoteCreateEvent.NoteCreateCommandResultEvent> {

    override fun handle(commands: Flow<NoteCreateCommand>): Flow<NoteCreateEvent.NoteCreateCommandResultEvent> {
        return commands.flatMapLatest { command ->
            when (command) {
                is NoteCreateCommand.EditDescription -> TODO()
                is NoteCreateCommand.EditIsPin -> TODO()
                is NoteCreateCommand.EditIsRead -> TODO()
                is NoteCreateCommand.EditTitle -> TODO()
                NoteCreateCommand.PressCreateButton -> TODO()
            }
        }
    }
}