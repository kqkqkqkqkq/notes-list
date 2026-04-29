package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import ru.koroutines.runSuspendCatching

class UpdateNoteUseCase(
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(note: Note): Result<Note> = runSuspendCatching {
        noteRepository.updateNote(note)
    }
}
