package com.example.noteslist.shared.ui.extensions

import android.graphics.Path
import android.graphics.RectF

fun Path.contains(x: Float, y: Float): Boolean {
    val bounds = RectF()
    computeBounds(bounds, true)
    return bounds.contains(x, y)
}
