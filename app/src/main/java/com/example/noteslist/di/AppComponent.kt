package com.example.noteslist.di

import com.example.feature_notes.di.NotesComponent


interface AppComponent {
    val notesComponent: NotesComponent
}

fun AppComponent(
    dependencies: AppComponentDependencies,
): AppComponent = object : AppComponent {

    override val notesComponent: NotesComponent
        get() = NotesComponent(dependencies.notesComponentDependencies)

}
