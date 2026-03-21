package com.example.noteslist.di

import com.example.noteslist.data.notes.source.local.LocalNoteDataSource
import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.feature.main.di.MainModuleDependencies
import com.example.noteslist.utils.provider.DispatcherProvider
import com.example.noteslist.utils.provider.NotesDispatcherProvider

interface AppComponent {
    val dataModule: DataModule
    val appModule: AppModule
}

fun AppComponent(): AppComponent = object : AppComponent {

    val notesDispatcherProvider by lazy { NotesDispatcherProvider() }

    val dataModuleDependencies = object : DataModuleDependencies {
        override val dataSource by lazy { LocalNoteDataSource() }
        override val dispatcherProvider = notesDispatcherProvider
    }

    val appModuleDependencies = object : AppModuleDependencies {
        override val mainModuleDependencies: MainModuleDependencies =
            object : MainModuleDependencies {
                override val noteRepository: NoteRepository = dataModule.repository
            }
    }


    override val dataModule: DataModule
        get() = DataModule(dataModuleDependencies)
    override val appModule: AppModule
        get() = AppModule(appModuleDependencies)
}