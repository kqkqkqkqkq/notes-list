package com.example.data_notes.source.models

import kotlinx.datetime.LocalDateTime

/**
 * Note Data Source Object
 */
data class NoteDso(
    val id: Int,
    val title: String,
    val description: String? = null,
    val date: LocalDateTime,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)
