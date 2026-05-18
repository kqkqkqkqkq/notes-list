package com.example.noteslist.shared.ui.components.note.attributes

import android.content.res.TypedArray
import androidx.core.graphics.toColorInt
import com.example.noteslist.R

data class NoteViewColors(
    val headerBackground: Int = "#FFDD2D".toColorInt(),
    val background: Int = "#FFFADE".toColorInt(),
    val pinBackground: Int = "#FFDD2D".toColorInt(),
    val titleText: Int = "#000000".toColorInt(),
    val descriptionText: Int = "#000000".toColorInt(),
    val dateText: Int = "#000000".toColorInt(),
    val icon: Int = "#000000".toColorInt(),
    val elevation: Int = "#000000".toColorInt(),
) {
    companion object {
        fun initColors(colors: NoteViewColors, arr: TypedArray) = NoteViewColors(
            headerBackground = arr.getColor(
                R.styleable.NoteView_noteHeaderBackgroundColor,
                colors.headerBackground,
            ),
            background = arr.getColor(
                R.styleable.NoteView_noteBackgroundColor,
                colors.background,
            ),
            pinBackground = arr.getColor(
                R.styleable.NoteView_notePinBackgroundColor,
                colors.pinBackground,
            ),
            titleText = arr.getColor(
                R.styleable.NoteView_noteTitleColor,
                colors.titleText,
            ),
            descriptionText = arr.getColor(
                R.styleable.NoteView_noteDescriptionColor,
                colors.descriptionText,
            ),
            dateText = arr.getColor(R.styleable.NoteView_noteDateColor, colors.dateText),
            icon = arr.getColor(R.styleable.NoteView_noteIconColor, colors.icon),
            elevation = arr.getColor(
                R.styleable.NoteView_noteElevationColor,
                colors.elevation,
            ),
        )
    }
}
