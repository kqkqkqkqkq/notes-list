package com.example.feature_notes.ui.create

import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.create.command.NoteCreateCommandsFlowHandler
import com.example.feature_notes.ui.create.state.NoteCreateState
import ru.k.shared_di.notes.create.NoteCreateModule
import ru.tinkoff.kotea.core.Store
import ru.tinkoff.kotea.logging.KoteaLoggingStore

const val STORE_TAG = "NOTE_CREATE_STORE"

class NoteCreateStore(
    private val noteCreateModule: NoteCreateModule,
) : Store<NoteCreateState, NoteCreateEvent, NoteCreateNews> by KoteaLoggingStore(
    initialState = NoteCreateState(NoteUio()),
    commandsFlowHandlers = listOf(NoteCreateCommandsFlowHandler()),
    update = NoteCreateUpdate(),
    tag = STORE_TAG,
)
