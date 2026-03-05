package com.example.noteslist.shared.ui.components.note

import android.graphics.Paint
import android.text.TextPaint

data class NoteViewPaints(
    val titlePaint: TextPaint = TextPaint(),
    val descriptionPaint: TextPaint = TextPaint(),
    val datePaint: TextPaint = TextPaint(),
    val headerBackgroundPaint: Paint = Paint(),
    val backgroundPaint: Paint = Paint(),
    val shadowPaint: Paint = Paint(),
    val readIndicatorPaint: Paint = Paint(),
    val pinPaint: Paint = Paint(),
)
