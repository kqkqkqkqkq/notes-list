package com.example.feature_notes.components.notes.list.holders

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.constants.DateFormat
import com.example.feature_notes.databinding.NoteItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import kotlinx.datetime.format

// TODO("pass onClick callbacks")
class NoteViewHolder(
    private val binding: NoteItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(note: NoteListViewTypeUio.SingleNote) {
        Log.e("NOTE HOLDER", "$note")
        val currentNote = note.note
        val noteItem = binding.noteItem
        noteItem.updateNote(
            currentNote.title,
            currentNote.description.orEmpty(),
            currentNote.date.date.format(DateFormat.FORMAT),
            currentNote.isRead,
            currentNote.isPinned,
        )
        noteItem.requestLayout()
    }
}
