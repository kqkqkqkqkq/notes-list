package com.example.noteslist.domain.notes.usecases

import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.domain.notes.models.Note

class GetNotesUseCase(
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(): Result<List<Note>> {
        return noteRepository.getNotes()
    }
}