package ru.k.shared_di

import ru.k.shared_di.notes.create.NoteCreateModule
import ru.k.shared_di.notes.create.NoteCreateModuleDependencies
import ru.k.shared_di.notes.details.NoteDetailsModule
import ru.k.shared_di.notes.details.NoteDetailsModuleDependencies
import ru.k.shared_di.notes.notes.NotesModule
import ru.k.shared_di.notes.notes.NotesModuleDependencies
import ru.k.shared_di.notes.settings.SettingsModule
import ru.k.shared_di.notes.settings.SettingsModuleDependencies

interface AppModule {
    val notesModule: NotesModule
    val noteDetailsModule: NoteDetailsModule
    val noteCreateModule: NoteCreateModule
    val settingsModule: SettingsModule
}

internal fun AppModule(
    notesModuleDependencies: NotesModuleDependencies,
    noteDetailsModuleDependencies: NoteDetailsModuleDependencies,
    noteCreateModuleDependencies: NoteCreateModuleDependencies,
    settingsModuleDependencies: SettingsModuleDependencies,
): AppModule = object : AppModule {

    override val notesModule: NotesModule
        get() = NotesModule(notesModuleDependencies)
    override val noteDetailsModule: NoteDetailsModule
        get() = NoteDetailsModule(noteDetailsModuleDependencies)
    override val noteCreateModule: NoteCreateModule
        get() = NoteCreateModule(noteCreateModuleDependencies)
    override val settingsModule: SettingsModule
        get() = SettingsModule(settingsModuleDependencies)
}
