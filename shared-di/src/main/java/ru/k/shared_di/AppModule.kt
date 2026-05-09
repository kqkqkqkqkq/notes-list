package ru.k.shared_di

import ru.k.shared_di.notes.create.NoteCreateModule
import ru.k.shared_di.notes.create.NoteCreateModuleDependencies
import ru.k.shared_di.notes.details.NoteDetailsModule
import ru.k.shared_di.notes.details.NoteDetailsModuleDependencies
import ru.k.shared_di.notes.notes.NotesModule
import ru.k.shared_di.notes.notes.NotesModuleDependencies

interface AppModule {
    val notesModule: NotesModule
    val noteDetailsModule: NoteDetailsModule
    val noteCreateModule: NoteCreateModule
}

fun AppModule(
    notesModuleDependencies: NotesModuleDependencies,
    noteDetailsModuleDependencies: NoteDetailsModuleDependencies,
    noteCreateModuleDependencies: NoteCreateModuleDependencies,
): AppModule = object : AppModule {

    override val notesModule: NotesModule
        get() = NotesModule(notesModuleDependencies)
    override val noteDetailsModule: NoteDetailsModule
        get() = NoteDetailsModule(noteDetailsModuleDependencies)
    override val noteCreateModule: NoteCreateModule
        get() = NoteCreateModule(noteCreateModuleDependencies)

}
