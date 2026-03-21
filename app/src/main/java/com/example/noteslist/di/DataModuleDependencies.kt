package com.example.noteslist.di

import com.example.noteslist.data.notes.source.NoteDataSource
import com.example.noteslist.utils.provider.DispatcherProvider

interface DataModuleDependencies {
    val dataSource: NoteDataSource
    val dispatcherProvider: DispatcherProvider
}
