package com.example.noteslist.di

import com.example.feature_notes.list.di.NotesModule


interface AppComponentModule {
    val notesModule: NotesModule
}

fun AppComponentModule(
    dependencies: AppModuleDependencies,
): AppComponentModule = object : AppComponentModule {

    override val notesModule: NotesModule
        get() = NotesModule(dependencies.notesModuleDependencies)

}
