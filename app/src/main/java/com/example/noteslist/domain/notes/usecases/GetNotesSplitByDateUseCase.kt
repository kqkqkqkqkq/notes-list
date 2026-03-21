package com.example.noteslist.domain.notes.usecases

import com.example.noteslist.domain.notes.NoteRepository
import com.example.noteslist.domain.notes.models.Note
import com.example.noteslist.domain.notes.models.NoteListViewType

// TODO("refactor this usecase")
// TODO("fix bug with chunking")
class GetNotesSplitByDateUseCase(
    private val noteRepository: NoteRepository,
) {
    suspend operator fun invoke(chunkSize: Int): Result<List<NoteListViewType>> = runCatching {
        val notes = noteRepository.getNotes().sortedWith(
            compareByDescending<Note> { it.date.date }
                .thenByDescending { it.isPinned },
        )

        val chunkedNotes = mutableListOf<NoteListViewType>()
        val chunk = mutableListOf<Note>()
        for (note in notes) {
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

        chunkedNotes
    }
}
