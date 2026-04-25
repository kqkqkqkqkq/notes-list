package com.example.noteslist.di

import ru.k.data_notes.source.NoteDataSource
import com.example.shared_coroutines.provider.DispatcherProvider

interface DataComponentDependencies {
    val dataSource: NoteDataSource
    val dispatcherProvider: DispatcherProvider
}
