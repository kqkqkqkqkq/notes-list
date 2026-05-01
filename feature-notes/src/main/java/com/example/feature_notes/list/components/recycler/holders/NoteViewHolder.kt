package com.example.feature_notes.list.components.recycler.holders

import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.constants.DateFormat
import com.example.feature_notes.databinding.NoteItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.shared_note_view.NoteViewClick
import kotlinx.datetime.format

class NoteViewHolder(
    private val binding: NoteItemBinding,
    private val onNoteClick: (NoteUio) -> Unit,
    private val onPinClick: (NoteUio) -> Unit,
    private val onLongPress: (NoteUio) -> Unit,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(note: NoteListViewTypeUio.SingleNote) {
        val currentNote = note.note
        val noteItem = binding.noteItem
        noteItem.updateNote(
            currentNote.title,
            currentNote.description.orEmpty(),
            currentNote.date?.date?.format(DateFormat.FORMAT),
            currentNote.isRead,
            currentNote.isPinned,
        )
        noteItem.click = object : NoteViewClick {
            override fun onNoteRead(isRead: Boolean) {
                val updatedNote = currentNote.copy(isRead = isRead)
                onNoteClick(updatedNote)
            }

            override fun onPin(isPinned: Boolean) {
                val updatedNote = currentNote.copy(isPinned = isPinned)
                onPinClick(updatedNote)
            }

            override fun onLongPress() {
                onLongPress(currentNote)
            }

        }
        noteItem.requestLayout()
    }
}
