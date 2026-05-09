package ru.k.shared_di

import android.content.Context
import ru.k.database_notes.NoteDatabase
import ru.k.shared_di.data.DataModule
import ru.k.shared_di.data.DataModuleDependencies
import ru.k.shared_di.notes.create.NoteCreateModuleDependencies
import ru.k.shared_di.notes.details.NoteDetailsModuleDependencies
import ru.k.shared_di.notes.navigation.NotesNavigator
import ru.k.shared_di.notes.notes.NotesModuleDependencies
import ru.koroutines.provider.DefaultDispatcherProvider


interface AppComponent {
    val dataModule: DataModule
    val appModule: AppModule
}

fun AppComponent(
    context: Context,
    notesNavigator: NotesNavigator,
): AppComponent = object : AppComponent {
    private val noteDispatcherProvider by lazy { DefaultDispatcherProvider() }
    private val noteDatabase by lazy { NoteDatabase(context) }

    val dataModuleDependencies = DataModuleDependencies(noteDatabase, noteDispatcherProvider)
    override val dataModule = DataModule(dataModuleDependencies)
    val notesModuleDependencies =
        NotesModuleDependencies(
            dataModule.repository,
            noteDispatcherProvider,
            notesNavigator.notesNavigationEvent
        )
    val noteDetailsModuleDependencies =
        NoteDetailsModuleDependencies(
            dataModule.repository,
            noteDispatcherProvider,
            notesNavigator.noteDetailsNavigationEvent,
        )
    val noteCreateModuleDependencies =
        NoteCreateModuleDependencies(
            dataModule.repository,
            noteDispatcherProvider,
            notesNavigator.noteCreateNavigationEvent,
        )
    override val appModule = AppModule(
        notesModuleDependencies,
        noteDetailsModuleDependencies,
        noteCreateModuleDependencies
    )
}
