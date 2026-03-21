package com.example.noteslist.feature.main.components.notes.list.holders

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.databinding.NoteItemBinding
import com.example.noteslist.feature.models.NoteListViewTypeUio

// TODO("pass onClick callbacks")
class NoteViewHolder(
    private val binding: NoteItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(note: NoteListViewTypeUio.SingleNote) {
        Log.e("NOTE HOLDER", "$note")
        val currentNote = note.note
        val noteItem = binding.noteItem
        noteItem.updateNote(
            currentNote.title.orEmpty(),
            currentNote.description.orEmpty(),
            currentNote.date?.date,
            currentNote.isRead,
            currentNote.isPinned,
        )
        noteItem.requestLayout()
    }
}
