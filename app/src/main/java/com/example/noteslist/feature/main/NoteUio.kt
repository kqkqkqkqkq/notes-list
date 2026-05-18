package com.example.noteslist.feature.main

import kotlinx.datetime.LocalDate

data class NoteUio(
    val title: String? = null,
    val description: String? = null,
    val date: LocalDate? = null,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
