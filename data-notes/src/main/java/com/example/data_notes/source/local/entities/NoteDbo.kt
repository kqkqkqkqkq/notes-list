package com.example.data_notes.source.local.entities

import kotlinx.datetime.LocalDateTime

data class NoteDbo(
    val id: Int,
    val title: String,
    val description: String? = null,
    val date: LocalDateTime,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
