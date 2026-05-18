package com.example.feature_notes.ui.notes

import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio

data class NotesContent(
    val chunkSize: Int = 4,
    val searchQuery: String = "",
    val notes: List<NoteUio> = emptyList(),
    val notesToShow: List<NoteListViewTypeUio> = emptyList(),
)
