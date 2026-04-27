package com.example.noteslist.di

import android.content.Context
import ru.k.data_notes.source.local.LocalNoteDataSource
import com.example.domain_notes.NoteRepository
import com.example.feature_notes.list.di.NotesModuleDependencies
import com.example.feature_notes.list.models.NoteUio
import com.example.noteslist.App
import com.example.noteslist.navigation.Screen
import com.example.shared_coroutines.provider.NoteDispatcherProvider
import ru.k.database_notes.NoteDatabase


interface AppComponent {
    val dataModule: DataModule
    val appComponentModule: AppComponentModule
}

fun AppComponent(context: Context): AppComponent = object : AppComponent {

    val noteDispatcherProvider by lazy { NoteDispatcherProvider() }
    val noteDatabase by lazy { NoteDatabase(context) }

    val dataModuleDependencies = object : DataModuleDependencies {
        override val dataSource by lazy { LocalNoteDataSource(noteDatabase) }
        override val dispatcherProvider = noteDispatcherProvider
    }

    val appModuleDependencies = object : AppModuleDependencies {
        override val notesModuleDependencies: NotesModuleDependencies =
            object : NotesModuleDependencies {
                override val noteRepository: NoteRepository = dataModule.repository
                override val navigateToCreate: (NoteUio?) -> Unit = { note ->
                    App.INSTANCE.router.navigateTo(Screen.createNoteScreen(note))
                }
            }
    }

    override val dataModule: DataModule
        get() = DataModule(dataModuleDependencies)
    override val appComponentModule: AppComponentModule
        get() = AppComponentModule(appModuleDependencies)
}
