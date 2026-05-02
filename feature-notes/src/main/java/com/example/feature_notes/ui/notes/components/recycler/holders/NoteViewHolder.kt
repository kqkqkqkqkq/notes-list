package com.example.feature_notes.ui.notes.components.recycler.holders

import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.constants.DateFormat
import com.example.feature_notes.databinding.NoteItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.notes.components.recycler.NotesAdapterListener
import com.example.shared_note_view.NoteViewClick
import kotlinx.datetime.format

class NoteViewHolder(
    private val binding: NoteItemBinding,
    private val notesAdapterListener: NotesAdapterListener,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(note: NoteListViewTypeUio.SingleNote) {
        val currentNote = note.note
        binding.noteItem.apply {
            click = object : NoteViewClick {
                override fun onNoteRead(isRead: Boolean) {
                    val updatedNote = currentNote.copy(isRead = isRead)
                    notesAdapterListener.onNoteClick(updatedNote)
                }

                override fun onPin(isPinned: Boolean) {
                    val updatedNote = currentNote.copy(isPinned = isPinned)
                    notesAdapterListener.onPinClick(updatedNote)
                }

                override fun onLongPress() {
                    notesAdapterListener.onLongPress(currentNote)
                }

            }
            updateNote(
                title = currentNote.title,
                description = currentNote.description.orEmpty(),
                date = currentNote.date?.date?.format(DateFormat.FORMAT),
                isRead = currentNote.isRead,
                isPinned = currentNote.isPinned,
            )
            requestLayout()
        }
    }
}
