package ru.k.database_notes

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ru.k.database_notes.converters.DateTimeConverter
import ru.k.database_notes.dao.NoteDao
import ru.k.database_notes.entities.NoteDbo

const val NOTE_DATABASE_NAME = "note_database"

class NoteDatabase internal constructor(private val database: NoteRoomDatabase) {
    val noteDao: NoteDao get() = database.noteDao()
}

@Database(entities = [NoteDbo::class], version = 1)
@TypeConverters(DateTimeConverter::class)
internal abstract class NoteRoomDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}

fun NoteDatabase(applicationContext: Context): NoteDatabase {
    val noteRoomDatabase = Room.databaseBuilder(
        checkNotNull(applicationContext.applicationContext),
        NoteRoomDatabase::class.java,
        NOTE_DATABASE_NAME,
    ).build()
    return NoteDatabase(noteRoomDatabase)
}
