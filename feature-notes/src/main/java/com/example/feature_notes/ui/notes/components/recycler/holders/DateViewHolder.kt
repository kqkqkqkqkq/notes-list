package com.example.feature_notes.ui.notes.components.recycler.holders

import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.constants.DateFormat
import com.example.feature_notes.databinding.DateItemBinding
import com.example.feature_notes.models.NoteListViewTypeUio
import kotlinx.datetime.format

class DateViewHolder(
    private val binding: DateItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(date: NoteListViewTypeUio.Date) {
        binding.dateText.text = date.date.format(DateFormat.FORMAT)
    }
}
