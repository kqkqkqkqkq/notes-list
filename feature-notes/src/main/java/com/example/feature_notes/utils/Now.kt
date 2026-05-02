package com.example.feature_notes.utils

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

fun now(): LocalDateTime {
    return Clock.System.now().toLocalDateTime(TimeZone.UTC)
}
