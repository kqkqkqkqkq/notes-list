package com.example.feature_notes.ui.create

import com.example.feature_notes.mapper.toNote
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import ru.k.shared_di.notes.create.NoteCreateModule
import ru.tinkoff.kotea.core.CommandsFlowHandler

@OptIn(ExperimentalCoroutinesApi::class)
class NoteCreateCommandsFlowHandler(
    private val noteCreateModule: NoteCreateModule,
) : CommandsFlowHandler<NoteCreateCommand, NoteCreateEvent.CommandResult> {

    override fun handle(commands: Flow<NoteCreateCommand>): Flow<NoteCreateEvent.CommandResult> {
        return commands.flatMapLatest { command ->
            flow {
                when (command) {
                    is NoteCreateCommand.UpdateDescription -> TODO()
                    is NoteCreateCommand.UpdatePin -> TODO()
                    is NoteCreateCommand.UpdateRead -> TODO()
                    is NoteCreateCommand.UpdateTitle -> TODO()
                    is NoteCreateCommand.PressCreateButton -> {
                        noteCreateModule.createNoteUseCase(command.note.toNote())
                        noteCreateModule.navigation.onNavigateBack()
                    }
                    NoteCreateCommand.PressNavigateBackButton -> noteCreateModule.navigation.onNavigateBack()
                }
            }
        }
    }
}