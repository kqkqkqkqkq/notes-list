package ru.k.database_notes.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

const val NOTE_TABLE_NAME = "note"

@Entity(tableName = NOTE_TABLE_NAME)
data class NoteDbo(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name="id")
    val id: Long = 0,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "description")
    val description: String? = null,
    @ColumnInfo(name = "date")
    val date: LocalDateTime,
    @ColumnInfo(name = "isRead")
    val isRead: Boolean = false,
    @ColumnInfo(name = "isPinned")
    val isPinned: Boolean = false,
)
