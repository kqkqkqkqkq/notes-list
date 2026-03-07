package com.example.noteslist.shared.ui.components.note.attributes

import android.content.res.TypedArray
import androidx.core.graphics.toColorInt
import com.example.noteslist.R

data class NoteViewIndicators(
    val readIndicatorTextColor: Int = "#4BD625".toColorInt(),
    val readIndicatorColor: Int = "#334BD625".toColorInt(),
    val readIndicatorText: Int = R.string.note_read,
    val unreadIndicatorTextColor: Int = "#D62525".toColorInt(),
    val unreadIndicatorColor: Int = "#33D62525".toColorInt(),
    val unreadIndicatorText: Int = R.string.note_unread,
    val indicatorCornerRadius: Float = 20f,
    val indicatorInnerPadding: Float = 20f,
) {
    companion object {
        fun initIndicators(indicators: NoteViewIndicators, arr: TypedArray) = NoteViewIndicators(
            readIndicatorTextColor = arr.getColor(
                R.styleable.NoteView_noteReadIndicatorTextColor,
                indicators.readIndicatorTextColor,
            ),
            readIndicatorColor = arr.getColor(
                R.styleable.NoteView_noteReadIndicatorColor,
                indicators.readIndicatorColor,
            ),
            readIndicatorText = arr.getResourceId(
                R.styleable.NoteView_noteReadIndicatorText,
                indicators.readIndicatorText,
            ),
            unreadIndicatorTextColor = arr.getColor(
                R.styleable.NoteView_noteUnreadIndicatorTextColor,
                indicators.unreadIndicatorTextColor,
            ),
            unreadIndicatorColor = arr.getColor(
                R.styleable.NoteView_noteUnreadIndicatorColor,
                indicators.unreadIndicatorColor,
            ),
            unreadIndicatorText = arr.getResourceId(
                R.styleable.NoteView_noteUnreadIndicatorText,
                indicators.unreadIndicatorText,
            ),
            indicatorCornerRadius = arr.getDimension(
                R.styleable.NoteView_noteIndicatorCornerRadius,
                indicators.indicatorCornerRadius,
            ),
            indicatorInnerPadding = arr.getDimension(
                R.styleable.NoteView_noteIndicatorInnerPadding,
                indicators.indicatorInnerPadding,
            ),
        )
    }
}
