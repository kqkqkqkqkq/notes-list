package com.example.feature_notes.components.list.holders

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.databinding.NoteStackItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.shared_note_stack_view.NoteStackAdapter
import com.example.shared_note_stack_view.NoteStackClick
import com.example.shared_note_view.NoteView
import com.example.shared_note_view.R
import kotlin.collections.get

// TODO("pass onClick callbacks")
class NoteStackViewHolder(
    private val binding: NoteStackItemBinding,
    private val onNoteClick: (NoteUio) -> Unit,
    private val onPinClick: (NoteUio) -> Unit,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(notes: NoteListViewTypeUio.NoteStack) {
        Log.e("STACK HOLDER", "$notes")
        val noteStackView = binding.noteStack
//
        noteStackView.click = object : NoteStackClick {
            override fun onNoteClickListener(position: Int, isRead: Boolean) {
                val currentNote = notes.notes[position]
                val updatedNote = currentNote.copy(isRead = isRead)
                onNoteClick(updatedNote)
//                viewModel.onAction(MainAction.UpdateNote(updatedNote))
            }

            override fun onPinClickListener(position: Int, isPinned: Boolean) {
                val currentNote = notes.notes[position]
                val updatedNote = currentNote.copy(isPinned = isPinned)
                onPinClick(updatedNote)
//                viewModel.onAction(MainAction.UpdateNote(updatedNote))
            }
        }

        val notesStackViewAdapter = object : NoteStackAdapter {
            override fun getItemCount() = notes.notes.size

            override fun onCreateView(parent: ViewGroup, position: Int): NoteView {
//                val noteView = LayoutInflater
//                    .from(parent.context)
//                    .inflate(R.layout.note_item, parent, false) as NoteView
                val noteView = NoteView(parent.context)

//                    noteView.setNote(notes[position].toNoteViewData())
                val currentNote = notes.notes[position]
                noteView.updateNote(
                    currentNote.title,
                    currentNote.description.orEmpty(),
                    currentNote.date.date.toString(),
                    currentNote.isRead,
                    currentNote.isPinned
                )
                return noteView
            }
        }

        noteStackView.setNotes(notesStackViewAdapter)
        noteStackView.requestLayout()
    }
}
