package com.example.noteslist.feature.main.holders

import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.databinding.NoteStackItemBinding
import com.example.noteslist.feature.main.MainViewType

class NoteStackViewHolder(
    private val binding: NoteStackItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(notes: MainViewType.NoteStack) {
        // TODO("set adapter for notes")
//        binding.noteStack.setNotes()
    }
}