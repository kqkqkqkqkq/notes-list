package com.example.noteslist.feature.models

import kotlinx.datetime.LocalDateTime

data class NoteUio(
    val id: Int,
    val title: String? = null,
    val description: String? = null,
    val date: LocalDateTime? = null,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
