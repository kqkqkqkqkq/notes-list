package com.example.noteslist.feature.main.holders

import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.databinding.NoteItemBinding
import com.example.noteslist.feature.main.MainViewType

class NoteViewHolder(
    private val binding: NoteItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(note: MainViewType.Note) {
        binding.noteItem.setNote(note.note)
    }
}