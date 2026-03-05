package com.example.noteslist.shared.ui.components.note

import androidx.core.graphics.toColorInt

data class NoteViewAttributes(
    val headerBackgroundActiveColor: Int = "#F5F5F5".toColorInt(),
    val backgroundActiveColor: Int = "#F5F5F5".toColorInt(),
    val titleActiveColor: Int = "#333333".toColorInt(),
    val descriptionActiveColor: Int = "#666666".toColorInt(),
    val dateActiveColor: Int = "#999999".toColorInt(),
    val readIndicatorActiveColor: Int = "#4CAF50".toColorInt(),
    val pinColor: Int = "#FFC107".toColorInt(),
    val titleTextSize: Float = 16f,
    val descriptionTextSize: Float = 14f,
    val dateTextSize: Float = 10f,
    val cornerRadius: Float = 12f,
    val elevation: Float = 4f,
)
