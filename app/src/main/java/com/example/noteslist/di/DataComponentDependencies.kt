package com.example.noteslist.di

import com.example.data_notes.source.NoteDataSource
import com.example.util_coroutine.provider.DispatcherProvider

interface DataComponentDependencies {
    val dataSource: NoteDataSource
    val dispatcherProvider: DispatcherProvider
}
