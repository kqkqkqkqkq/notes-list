package com.example.feature_notes.list.models

import kotlinx.datetime.LocalDateTime

data class NoteUio(
    val id: Int,
    val title: String,
    val description: String? = null,
    val date: LocalDateTime,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
