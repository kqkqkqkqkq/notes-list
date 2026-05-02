package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import ru.koroutines.runSuspendCatching

class GetNotesUseCase (
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(): Result<List<Note>> = runSuspendCatching {
        noteRepository.getNotes()
    }
}