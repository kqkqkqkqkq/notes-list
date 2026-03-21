package com.example.noteslist.feature.main.components.notes.list

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.R
import com.example.noteslist.databinding.NoteItemBinding
import com.example.noteslist.databinding.NoteStackItemBinding
import com.example.noteslist.feature.main.components.notes.list.holders.NoteStackViewHolder
import com.example.noteslist.feature.main.components.notes.list.holders.NoteViewHolder
import com.example.noteslist.feature.models.NoteListViewTypeUio

class MainAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items = emptyList<NoteListViewTypeUio>()

    fun setItems(newItems: List<NoteListViewTypeUio>) {
        items = newItems
        Log.e("ADAPTER", "$items")
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            R.layout.note_item -> NoteViewHolder(NoteItemBinding.inflate(inflater))
            R.layout.note_stack_item -> NoteStackViewHolder(NoteStackItemBinding.inflate(inflater))
            else -> throw IllegalArgumentException("Unknown view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is NoteViewHolder -> holder.bind(items[position] as NoteListViewTypeUio.SingleNote)
            is NoteStackViewHolder -> holder.bind(items[position] as NoteListViewTypeUio.NoteStack)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is NoteListViewTypeUio.SingleNote -> R.layout.note_item
            is NoteListViewTypeUio.NoteStack -> R.layout.note_stack_item
        }
    }

    override fun getItemCount() = items.size
}
