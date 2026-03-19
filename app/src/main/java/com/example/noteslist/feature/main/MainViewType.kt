package com.example.noteslist.feature.main

import com.example.noteslist.shared.ui.components.note.NoteViewData

sealed interface MainViewType {
    data class Note(val note: NoteViewData): MainViewType
    data class NoteStack(val notes: List<NoteViewData>): MainViewType
}