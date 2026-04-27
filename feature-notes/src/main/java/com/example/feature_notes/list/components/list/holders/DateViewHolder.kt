package com.example.feature_notes.list.components.list.holders

import androidx.recyclerview.widget.RecyclerView
import com.example.feature_notes.list.constants.DateFormat
import com.example.feature_notes.databinding.DateItemBinding
import com.example.feature_notes.list.models.NoteListViewTypeUio
import kotlinx.datetime.format

class DateViewHolder(
    private val binding: DateItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(date: NoteListViewTypeUio.Date) {
        binding.dateText.text = date.date.format(DateFormat.FORMAT)
    }
}
