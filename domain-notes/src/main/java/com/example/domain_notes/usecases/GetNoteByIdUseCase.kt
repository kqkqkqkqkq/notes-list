package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note

class GetNoteByIdUseCase(
    private val repository: NoteRepository,
) {
    suspend operator fun invoke(id: Long): Result<Note?> = runCatching {
        repository.getNoteById(id)
    }
}
