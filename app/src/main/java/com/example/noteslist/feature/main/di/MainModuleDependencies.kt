package com.example.noteslist.feature.main.di

import com.example.noteslist.domain.notes.NoteRepository

interface MainModuleDependencies {
    val noteRepository: NoteRepository
}
