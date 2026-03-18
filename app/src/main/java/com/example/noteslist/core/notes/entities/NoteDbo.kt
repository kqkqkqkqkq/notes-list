package com.example.noteslist.core.notes.entities

import kotlinx.datetime.LocalDateTime

data class NoteDbo(
    val id: Int,
    val title: String? = null,
    val description: String? = null,
    val date: LocalDateTime? = null,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
