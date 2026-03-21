package com.example.noteslist.domain.notes.usecases

import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.domain.notes.models.Note

class UpdateNoteUseCase(
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(note: Note): Result<Note> = runCatching {
        noteRepository.updateNote(note)
    }
}
