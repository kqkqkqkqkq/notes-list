package com.example.domain_notes.usecases

import com.example.domain_notes.NoteRepository
import com.example.domain_notes.models.Note
import com.example.domain_notes.models.NoteListViewType
import kotlinx.datetime.LocalDate

// TODO("fix bug with chunking")
class GetNotesSplitByDateUseCase(
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(chunkSize: Int): Result<List<NoteListViewType>> = runCatching {
        // TODO(push date to chunks)
        val notes = noteRepository.getNotes()
        val sortedNotes = sortNotes(notes)
        val chunkedNotes = createChunk(sortedNotes, chunkSize)
        chunkedNotes
    }

    private fun sortNotes(notes: List<Note>): List<Note> {
        return notes.sortedWith(
            compareByDescending<Note> { it.date.date }
                .thenByDescending { it.isPinned },
        )
    }

    private fun createChunk(notes: List<Note>, chunkSize: Int): List<NoteListViewType> {
        var currentDate: LocalDate? = null
        val chunkedNotes = mutableListOf<NoteListViewType>()
        val chunk = mutableListOf<Note>()
        for (note in notes) {
            if (currentDate == null) {
                currentDate = note.date.date
                chunkedNotes.add(NoteListViewType.Date(currentDate))
            }
            if (note.date.date != currentDate) {
                currentDate = note.date.date
                chunkedNotes.add(NoteListViewType.Date(currentDate))
            }
            if (note.isPinned) {
                chunkedNotes.add(NoteListViewType.SingleNote(note))
                if (chunk.size > 1) {
                    chunkedNotes.add(NoteListViewType.NoteStack(chunk.toList()))
                    chunk.clear()
                }
            } else {
                if (chunk.size < chunkSize - 1) {
                    chunk.add(note)
                } else {
                    chunk.add(note)
                    chunkedNotes.add(NoteListViewType.NoteStack(chunk.toList()))
                    chunk.clear()
                }
            }
        }

        if (chunk.size > 1) {
            chunkedNotes.add(NoteListViewType.NoteStack(chunk.toList()))
            chunk.clear()
        }

//        Log.e("NOTES", "${result.map { viewType ->
//            when (viewType) {
//                is NoteListViewType.NoteStack -> viewType.notes.map { note -> note.id to note.date.date }
//                is NoteListViewType.SingleNote -> viewType.note.id to viewType.note.date.date
//            }
//        }}")
        return chunkedNotes
    }
}
