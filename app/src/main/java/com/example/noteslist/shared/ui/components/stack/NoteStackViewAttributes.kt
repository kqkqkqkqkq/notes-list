package com.example.noteslist.shared.ui.components.stack

import android.content.res.TypedArray
import com.example.noteslist.R

data class NoteStackViewAttributes(
    val leftOffset: Float = 0f,
    val topOffset: Float = 0f,
    val space: Float = 30f,
) {
    companion object {
        fun init(attributes: NoteStackViewAttributes, arr: TypedArray) = NoteStackViewAttributes(
            leftOffset = arr.getDimension(
                R.styleable.NoteStackView_stackLeftOffset,
                attributes.leftOffset,
            ),
            topOffset = arr.getDimension(
                R.styleable.NoteStackView_stackTopOffset,
                attributes.topOffset,
            ),
            space = arr.getDimension(
                R.styleable.NoteStackView_stackSpace,
                attributes.space,
            ),
        )
    }
}
