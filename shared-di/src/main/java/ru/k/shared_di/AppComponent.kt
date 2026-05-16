package ru.k.shared_di

import android.content.Context
import ru.k.database_notes.NoteDatabase
import ru.k.datastore_settings.SettingsDataStoreImpl
import ru.k.shared_di.data.note.NoteDataModule
import ru.k.shared_di.data.note.NoteDataModuleDependencies
import ru.k.shared_di.data.settings.SettingsDataModule
import ru.k.shared_di.data.settings.SettingsDataModuleDependencies
import ru.k.shared_di.notes.create.NoteCreateModuleDependencies
import ru.k.shared_di.notes.details.NoteDetailsModuleDependencies
import ru.k.shared_di.notes.navigation.NotesNavigator
import ru.k.shared_di.notes.notes.NotesModuleDependencies
import ru.k.shared_di.notes.settings.SettingsModuleDependencies
import ru.koroutines.provider.DefaultDispatcherProvider


interface AppComponent {
    val noteDataModule: NoteDataModule
    val settingsDataModule: SettingsDataModule
    val appModule: AppModule
}

fun AppComponent(
    context: Context,
    notesNavigator: NotesNavigator,
): AppComponent = object : AppComponent {
    private val noteDispatcherProvider by lazy { DefaultDispatcherProvider() }
    private val noteDatabase by lazy { NoteDatabase(context) }
    private val settingsDataStore by lazy { SettingsDataStoreImpl(context) }
    private val noteDataModuleDependencies = NoteDataModuleDependencies(noteDatabase, noteDispatcherProvider)
    private val settingsDataModuleDependencies = SettingsDataModuleDependencies(settingsDataStore, noteDispatcherProvider)

    override val noteDataModule = NoteDataModule(noteDataModuleDependencies)
    override val settingsDataModule = SettingsDataModule(settingsDataModuleDependencies)
    private val notesModuleDependencies =
        NotesModuleDependencies(
            noteDataModule.noteRepository,
            noteDispatcherProvider,
            notesNavigator.notesNavigationEvent
        )
    private val noteDetailsModuleDependencies =
        NoteDetailsModuleDependencies(
            noteDataModule.noteRepository,
            noteDispatcherProvider,
            notesNavigator.noteDetailsNavigationEvent,
        )
    private val noteCreateModuleDependencies =
        NoteCreateModuleDependencies(
            noteDataModule.noteRepository,
            noteDispatcherProvider,
            notesNavigator.noteCreateNavigationEvent,
        )
    private val settingsModuleDependencies =
        SettingsModuleDependencies(
            settingsDataModule.settingsRepository,
            noteDispatcherProvider,
        )

    override val appModule = AppModule(
        notesModuleDependencies,
        noteDetailsModuleDependencies,
        noteCreateModuleDependencies,
        settingsModuleDependencies,
    )
}
