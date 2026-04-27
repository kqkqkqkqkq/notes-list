package ru.k.shared_di

import android.content.Context
import com.example.shared_coroutines.provider.NoteDispatcherProvider
import ru.k.database_notes.NoteDatabase
import ru.k.shared_di.data.DataModule
import ru.k.shared_di.data.DataModuleDependencies
import ru.k.shared_di.notes.create.CreateNoteModuleDependencies
import ru.k.shared_di.notes.list.NotesModuleDependencies
import ru.k.shared_di.notes.navigation.NotesNavigator


interface AppComponent {
    val dataModule: DataModule
    val appModule: AppModule
}

fun AppComponent(
    context: Context,
    notesNavigator: NotesNavigator,
): AppComponent = object : AppComponent {
    private val noteDispatcherProvider by lazy { NoteDispatcherProvider() }
    private val noteDatabase by lazy { NoteDatabase(context) }

    val dataModuleDependencies = DataModuleDependencies(noteDatabase, noteDispatcherProvider)
    override val dataModule = DataModule(dataModuleDependencies)
    val notesModuleDependencies =
        NotesModuleDependencies(dataModule.repository, notesNavigator.notesNavigationEvent)
    val createNoteModuleDependencies =
        CreateNoteModuleDependencies(dataModule.repository, notesNavigator.createNotesNavigationEvent)
    override val appModule = AppModule(notesModuleDependencies, createNoteModuleDependencies)
}
