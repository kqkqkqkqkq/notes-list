package ru.k.database_notes.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import ru.k.database_notes.entities.NOTE_TABLE_NAME
import ru.k.database_notes.entities.NoteDbo

@Dao
interface NoteDao {
    @Query("SELECT * FROM $NOTE_TABLE_NAME")
    suspend fun getAll(): List<NoteDbo>

    @Query("SELECT * FROM $NOTE_TABLE_NAME WHERE id = :id")
    fun findById(id: Long): NoteDbo?

    @Insert
    suspend fun insert(note: NoteDbo): Long

    @Update
    suspend fun update(note: NoteDbo)

    @Delete
    suspend fun delete(note: NoteDbo)
}