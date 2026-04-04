package com.example.feature_notes.di

import com.example.domain_notes.NoteRepository
import com.example.feature_notes.models.NoteUio

interface NotesComponentDependencies {
    val noteRepository: NoteRepository
    val navigateToCreate: (NoteUio?) -> Unit
}
