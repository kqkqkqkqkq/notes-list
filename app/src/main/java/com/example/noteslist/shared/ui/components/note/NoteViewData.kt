package com.example.noteslist.shared.ui.components.note

import kotlinx.datetime.LocalDate

data class NoteViewData(
    val title: String = "",
    val description: String = "",
    val date: LocalDate? = null,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
