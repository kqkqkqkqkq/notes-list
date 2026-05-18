package ru.k.database_notes.converters

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.toLocalDateTime

internal class DateTimeConverter {
    @TypeConverter
    fun fromTimeStamp(value: String?): LocalDateTime? {
        val dateTime = value?.let { LocalDateTime.parse(it) }
        return dateTime
    }

    @TypeConverter
    fun toTimeStamp(date: LocalDateTime?): String? {
        return date?.toString()
    }
}