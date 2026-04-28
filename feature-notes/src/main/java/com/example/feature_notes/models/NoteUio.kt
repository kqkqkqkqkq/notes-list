package com.example.feature_notes.models

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

data class NoteUio(
    val id: Long? = null,
    val title: String = "",
    val description: String? = null,
    val date: LocalDateTime? = null,
    val isRead: Boolean = false,
    val isPinned: Boolean = false,
)

fun now(): LocalDateTime {
    val now = Clock.System.now().toLocalDateTime(TimeZone.UTC)
    return now
}
