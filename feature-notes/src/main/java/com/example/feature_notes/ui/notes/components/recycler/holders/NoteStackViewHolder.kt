package com.example.feature_notes.ui.notes.components.recycler.holders

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.databinding.NoteStackItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.notes.components.recycler.NotesAdapterListener
import com.example.shared_note_stack_view.NoteStackAdapter
import com.example.shared_note_stack_view.NoteStackClick
import com.example.shared_note_view.NoteView

class NoteStackViewHolder(
    private val binding: NoteStackItemBinding,
    private val notesAdapterListener: NotesAdapterListener,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(notes: NoteListViewTypeUio.NoteStack) {
        val notesStackViewAdapter = object : NoteStackAdapter {
            override fun getItemCount() = notes.notes.size

            override fun onCreateView(parent: ViewGroup, position: Int): NoteView {
                val noteView = NoteView(parent.context)

                val currentNote = notes.notes[position]
                noteView.updateNote(
                    title = currentNote.title,
                    description = currentNote.description.orEmpty(),
                    date = currentNote.date?.date.toString(),
                    isRead = currentNote.isRead,
                    isPinned = currentNote.isPinned,
                )
                return noteView
            }
        }

        binding.noteStack.apply {
            click = object : NoteStackClick {
                override fun onNoteClickListener(position: Int, isRead: Boolean) {
                    val currentNote = notes.notes[position]
                    val updatedNote = currentNote.copy(isRead = isRead)
                    notesAdapterListener.onNoteClick(updatedNote)
                }

                override fun onPinClickListener(position: Int, isPinned: Boolean) {
                    val currentNote = notes.notes[position]
                    val updatedNote = currentNote.copy(isPinned = isPinned)
                    notesAdapterListener.onPinClick(updatedNote)
                }

                override fun onLongPressListener(position: Int) {
                    notesAdapterListener.onLongPress(notes.notes[position])
                }
            }

            setNotes(notesStackViewAdapter)
            requestLayout()
        }
    }
}
