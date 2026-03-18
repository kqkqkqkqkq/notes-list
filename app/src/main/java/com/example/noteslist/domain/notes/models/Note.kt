package com.example.noteslist.domain.notes.models

import kotlinx.datetime.LocalDateTime

data class Note(
    val id: Int,
    val title: String? = null,
    val description: String? = null,
    val date: LocalDateTime? = null,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
