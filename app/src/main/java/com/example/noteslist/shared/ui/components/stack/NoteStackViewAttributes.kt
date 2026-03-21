package com.example.noteslist.shared.ui.components.stack

import android.content.res.TypedArray
import androidx.core.graphics.toColorInt
import com.example.noteslist.R

data class NoteStackViewAttributes(
    val leftOffset: Int = 0,
    val topOffset: Int = 0,
    val space: Int = 30,
    val textColor: Int = "#7A7A7A".toColorInt(),
    val textSize: Float = 20f,
    val text: Int = R.string.collapse,
) {
    companion object {
        fun init(attributes: NoteStackViewAttributes, arr: TypedArray) = NoteStackViewAttributes(
            leftOffset = arr.getDimension(
                R.styleable.NoteStackView_stackLeftOffset,
                attributes.leftOffset.toFloat(),
            ).toInt(),
            topOffset = arr.getDimension(
                R.styleable.NoteStackView_stackTopOffset,
                attributes.topOffset.toFloat(),
            ).toInt(),
            space = arr.getDimension(
                R.styleable.NoteStackView_stackSpace,
                attributes.space.toFloat(),
            ).toInt(),
            textColor = arr.getColor(
                R.styleable.NoteStackView_stackTextColor,
                attributes.textColor,
            ),
            textSize = arr.getDimension(
                R.styleable.NoteStackView_stackTextSize,
                attributes.textSize,
            ),
            text = arr.getResourceId(
                R.styleable.NoteStackView_stackText,
                attributes.text,
            ),
        )
    }
}
