package com.example.feature_notes.ui.notes

import com.example.feature_notes.models.NoteListViewTypeUio

data class NotesContent(
    val searchQuery: String = "",
    val chunkSize: Int = 1,
    val notes: List<NoteListViewTypeUio>,
)
