package com.example.feature_notes.di

import com.example.domain_notes.NoteRepository

interface NotesComponentDependencies {
    val noteRepository: NoteRepository
}
