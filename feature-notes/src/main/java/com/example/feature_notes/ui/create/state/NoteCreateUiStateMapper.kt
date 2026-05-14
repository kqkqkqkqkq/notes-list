package com.example.feature_notes.ui.create.state

import com.example.feature_notes.models.NoteUio
import ru.tinkoff.kotea.android.ui.ResourcesProvider
import ru.tinkoff.kotea.android.ui.UiStateMapper

class NoteCreateUiStateMapper : UiStateMapper<NoteCreateState, NoteCreateUiState> {
    override fun ResourcesProvider.map(state: NoteCreateState): NoteCreateUiState {
        return NoteCreateUiState(state.note)
    }
}