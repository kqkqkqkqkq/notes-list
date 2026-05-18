package com.example.noteslist.shared.ui.components.note

import android.R.attr.elevation
import android.graphics.Paint
import android.text.TextPaint
import com.example.noteslist.shared.ui.components.note.NoteViewAttributes

data class NoteViewPaints(
    val titlePaint: TextPaint = TextPaint(),
    val descriptionPaint: TextPaint = TextPaint(),
    val datePaint: TextPaint = TextPaint(),
    val indicatorTextPaint: TextPaint = TextPaint(),
    val headerBackgroundPaint: Paint = Paint(),
    val pinPaint: Paint = Paint(),
    val backgroundPaint: Paint = Paint(),
    val indicatorBackgroundPaint: Paint = Paint(),
) {
    companion object {
        fun init(attributes: NoteViewAttributes) = NoteViewPaints(
            titlePaint = TextPaint().apply {
                isAntiAlias = true
                textSize = attributes.sizes.titleText
                color = attributes.colors.titleText
                isFakeBoldText = true
            },
            descriptionPaint = TextPaint().apply {
                isAntiAlias = true
                textSize = attributes.sizes.descriptionText
                color = attributes.colors.descriptionText
            },
            datePaint = TextPaint().apply {
                isAntiAlias = true
                textSize = attributes.sizes.dateText
                color = attributes.colors.dateText
                isFakeBoldText = true
            },
            indicatorTextPaint = TextPaint().apply {
                isAntiAlias = true
                textSize = attributes.sizes.indicatorText
                isFakeBoldText = true
            },
            headerBackgroundPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.colors.headerBackground
            },
            backgroundPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.colors.background
                setShadowLayer(
                    attributes.effects.elevation,
                    attributes.effects.elevation,
                    attributes.effects.elevation,
                    attributes.colors.elevation,
                )
            },
            indicatorBackgroundPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
            },
            pinPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.FILL
                color = attributes.colors.pinBackground
                setShadowLayer(
                    attributes.effects.elevation,
                    attributes.effects.elevation,
                    attributes.effects.elevation,
                    attributes.colors.elevation,
                )
            },
        )
    }
}
