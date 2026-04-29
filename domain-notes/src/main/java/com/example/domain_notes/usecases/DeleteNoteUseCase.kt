package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import ru.koroutines.runSuspendCatching

class DeleteNoteUseCase(
    private val repository: NoteRepository,
) {
    suspend operator fun invoke(note: Note) : Result<Note> = runSuspendCatching {
        repository.deleteNote(note)
    }
}
