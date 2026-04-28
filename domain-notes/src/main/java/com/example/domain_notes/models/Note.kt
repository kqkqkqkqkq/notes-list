package com.example.domain_notes.models

import kotlinx.datetime.LocalDateTime

data class Note(
    val id: Long? = null,
    val title: String,
    val description: String? = null,
    val date: LocalDateTime,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
