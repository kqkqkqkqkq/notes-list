package com.example.feature_notes.list.di

import com.example.domain_notes.NoteRepository
import com.example.feature_notes.list.models.NoteUio

interface NotesModuleDependencies {
    val noteRepository: NoteRepository
    val navigateToCreate: (NoteUio?) -> Unit
}
