package com.example.noteslist.di

import com.example.data_notes.source.local.LocalNoteDataSource
import com.example.domain_notes.NoteRepository
import com.example.feature_notes.di.NotesComponentDependencies
import com.example.feature_notes.models.NoteUio
import com.example.noteslist.App
import com.example.noteslist.navigation.Screen
import com.example.shared_coroutines.provider.NoteDispatcherProvider


interface AppModule {
    val dataComponent: DataComponent
    val appComponent: AppComponent
}

fun AppModule(): AppModule = object : AppModule {

    val noteDispatcherProvider by lazy { NoteDispatcherProvider() }

    val dataComponentDependencies = object : DataComponentDependencies {
        override val dataSource by lazy { LocalNoteDataSource() }
        override val dispatcherProvider = noteDispatcherProvider
    }

    val appComponentDependencies = object : AppComponentDependencies {
        override val notesComponentDependencies: NotesComponentDependencies =
            object : NotesComponentDependencies {
                override val noteRepository: NoteRepository = dataComponent.repository
                override val navigateToCreate: (NoteUio?) -> Unit = { note ->
                    App.INSTANCE.router.navigateTo(Screen.createNoteScreen(note))
                }
            }
    }

    override val dataComponent: DataComponent
        get() = dataComponent(dataComponentDependencies)
    override val appComponent: AppComponent
        get() = AppComponent(appComponentDependencies)
}
