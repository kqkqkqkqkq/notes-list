package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import ru.koroutines.runSuspendCatching

class GetNoteByIdUseCase(
    private val repository: NoteRepository,
) {
    suspend operator fun invoke(id: Long): Result<Note?> = runSuspendCatching {
        repository.getNoteById(id)
    }
}
