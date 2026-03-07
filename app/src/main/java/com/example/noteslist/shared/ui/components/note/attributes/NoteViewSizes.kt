package com.example.noteslist.shared.ui.components.note.attributes

import android.content.res.TypedArray
import com.example.noteslist.R

data class NoteViewSizes(
    val icon: Float = 150f,
    val pin: Float = 200f,
    val titleText: Float = 80f,
    val descriptionText: Float = 50f,
    val dateText: Float = 50f,
    val indicatorText: Float = 40f,
) {
    companion object {
        fun initSizes(sizes: NoteViewSizes, arr: TypedArray) = NoteViewSizes(
            icon = arr.getDimension(
                R.styleable.NoteView_noteIconSize,
                sizes.icon,
            ),
            pin = arr.getDimension(
                R.styleable.NoteView_notePinSize,
                sizes.pin,
            ),
            titleText = arr.getDimension(
                R.styleable.NoteView_noteTitleTextSize,
                sizes.titleText,
            ),
            descriptionText = arr.getDimension(
                R.styleable.NoteView_noteDescriptionTextSize,
                sizes.descriptionText,
            ),
            dateText = arr.getDimension(
                R.styleable.NoteView_noteDateTextSize,
                sizes.dateText,
            ),
            indicatorText = arr.getDimension(
                R.styleable.NoteView_noteIndicatorTextSize,
                sizes.indicatorText,
            ),
        )
    }
}
