package com.example.noteslist.domain.notes.usecases

import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.domain.notes.models.Note

class GetNotesSplitByDateUseCase(
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(chunkSize: Int): Result<List<List<Note>>> = runCatching {
        // TODO("create algorithm for splitting notes into chunks with CORRECT date range")
        // TODO("add more testing data for notes")
        val notes = noteRepository.getNotes()
        val sortedNotes = notes.sortedBy { it.date }
        val chunkedNotes = mutableListOf<List<Note>>()
        val chunk = mutableListOf<Note>()
        sortedNotes.forEach { note ->
            if (note.isPinned) {
                chunkedNotes.add(listOf(note))
            } else {
                if (chunk.size < chunkSize) {
                    chunk.add(note)
                } else {
                    chunkedNotes.add(chunk)
                    chunk.clear()
                }
            }
        }

        println(chunkedNotes)

        chunkedNotes
    }
}