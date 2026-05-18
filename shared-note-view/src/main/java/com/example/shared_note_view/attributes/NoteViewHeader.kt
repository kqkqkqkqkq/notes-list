package com.example.shared_note_view.attributes

import android.content.res.TypedArray
import com.example.shared_note_view.R

data class NoteViewHeader(
    val headerHeight: Float = 120f,
    val headerCornerRadius: Float = 0f,
) {
    companion object {
        fun initHeader(header: NoteViewHeader, arr: TypedArray) = NoteViewHeader(
            headerCornerRadius = arr.getDimension(
                R.styleable.NoteView_noteHeaderCornerRadius,
                header.headerCornerRadius,
            ),
            headerHeight = arr.getDimension(
                R.styleable.NoteView_noteHeaderHeight,
                header.headerHeight,
            ),
        )
    }
}
