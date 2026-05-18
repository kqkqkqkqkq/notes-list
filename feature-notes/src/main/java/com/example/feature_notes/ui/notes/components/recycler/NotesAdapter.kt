package com.example.feature_notes.ui.notes.components.recycler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.R
import com.example.feature_notes.databinding.DateItemBinding
import com.example.feature_notes.databinding.NoteItemBinding
import com.example.feature_notes.databinding.NoteStackItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import com.example.feature_notes.models.NoteUio
import com.example.feature_notes.ui.notes.components.recycler.holders.DateViewHolder
import com.example.feature_notes.ui.notes.components.recycler.holders.NoteStackViewHolder
import com.example.feature_notes.ui.notes.components.recycler.holders.NoteViewHolder

interface NotesAdapterListener {
    fun onNoteClick(note: NoteUio)
    fun onPinClick(note: NoteUio)
    fun onLongPress(note: NoteUio, view: View)
}

class NotesAdapter(
    private val notesAdapterListener: NotesAdapterListener,
) : ListAdapter<NoteListViewTypeUio, RecyclerView.ViewHolder>(diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            R.layout.note_item -> NoteViewHolder(
                NoteItemBinding.inflate(inflater, parent, false),
                notesAdapterListener
            )

            R.layout.note_stack_item ->
                NoteStackViewHolder(
                    NoteStackItemBinding.inflate(inflater, parent, false),
                    notesAdapterListener
                )

            R.layout.date_item -> DateViewHolder(DateItemBinding.inflate(inflater, parent, false))
            else -> throw IllegalArgumentException("Unknown view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is NoteViewHolder -> holder.bind(currentList[position] as NoteListViewTypeUio.SingleNote)
            is NoteStackViewHolder -> holder.bind(currentList[position] as NoteListViewTypeUio.NoteStack)
            is DateViewHolder -> holder.bind(currentList[position] as NoteListViewTypeUio.Date)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (currentList[position]) {
            is NoteListViewTypeUio.SingleNote -> R.layout.note_item
            is NoteListViewTypeUio.NoteStack -> R.layout.note_stack_item
            is NoteListViewTypeUio.Date -> R.layout.date_item
        }
    }

    override fun getItemCount() = currentList.size

    companion object {
        private val diffCallback = object : DiffUtil.ItemCallback<NoteListViewTypeUio>() {
            override fun areItemsTheSame(old: NoteListViewTypeUio, new: NoteListViewTypeUio) =
                when (old) {
                    is NoteListViewTypeUio.Date if new is NoteListViewTypeUio.Date -> old.date == new.date
                    is NoteListViewTypeUio.SingleNote if new is NoteListViewTypeUio.SingleNote ->
                        old.note.id == new.note.id

                    is NoteListViewTypeUio.NoteStack if new is NoteListViewTypeUio.NoteStack ->
                        new.notes.isNotEmpty() && old.notes.first().id == new.notes.first().id

                    else -> false
                }

            override fun areContentsTheSame(old: NoteListViewTypeUio, new: NoteListViewTypeUio) =
                old == new
        }
    }
}