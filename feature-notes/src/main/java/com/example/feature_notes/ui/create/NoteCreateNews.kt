package com.example.feature_notes.ui.create

import com.example.feature_notes.models.NoteUio
import com.github.terrakok.cicerone.Screen

sealed interface NoteCreateNews {

    object NavigateBack : NoteCreateNews

    data class CreateNote(val note: NoteUio) : NoteCreateNews
}
