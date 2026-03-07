package com.example.noteslist.shared.ui.components.note.attributes

import android.content.res.TypedArray
import com.example.noteslist.R

data class NoteViewEffects(
    val alpha: Float = 0.3f,
    val innerPadding: Float = 8f,
    val pinPadding: Float = 30f,
    val cornerRadius: Float = 36f,
    val elevation: Float = 0f,
) {
    companion object {
        fun initEffects(effects: NoteViewEffects, arr: TypedArray) = NoteViewEffects(
            alpha = arr.getFloat(
                R.styleable.NoteView_noteDisabledAlpha,
                effects.alpha,
            ),
            innerPadding = arr.getDimension(
                R.styleable.NoteView_noteInnerPadding,
                effects.innerPadding,
            ),
            pinPadding = arr.getDimension(
                R.styleable.NoteView_notePinPadding,
                effects.pinPadding,
            ),
            cornerRadius = arr.getDimension(
                R.styleable.NoteView_noteCornerRadius,
                effects.cornerRadius,
            ),
            elevation = arr.getDimension(
                R.styleable.NoteView_noteElevation,
                effects.elevation,
            ),
        )
    }
}
