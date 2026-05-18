package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import ru.koroutines.runSuspendCatching

class CreateNoteUseCase(
    private val repository: NoteRepository,
) {
    suspend operator fun invoke(note: Note): Result<Note> = runSuspendCatching {
        require(note.title.length > 2) { "Title must have at least 2 characters" }
        repository.insertNote(note)
    }
}
