package ru.k.shared_di

import ru.k.shared_di.notes.create.CreateNoteModule
import ru.k.shared_di.notes.create.CreateNoteModuleDependencies
import ru.k.shared_di.notes.notes.NotesModule
import ru.k.shared_di.notes.notes.NotesModuleDependencies

interface AppModule {
    val notesModule: NotesModule
    val createNoteModule: CreateNoteModule
}

fun AppModule(
    notesModuleDependencies: NotesModuleDependencies,
    createNoteModuleDependencies: CreateNoteModuleDependencies,
): AppModule = object : AppModule {

    override val notesModule: NotesModule
        get() = NotesModule(notesModuleDependencies)
    override val createNoteModule: CreateNoteModule
        get() = CreateNoteModule(createNoteModuleDependencies)

}
