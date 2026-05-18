package com.example.shared_note_view

import android.content.res.TypedArray
import com.example.shared_note_view.attributes.NoteViewColors
import com.example.shared_note_view.attributes.NoteViewEffects
import com.example.shared_note_view.attributes.NoteViewHeader
import com.example.shared_note_view.attributes.NoteViewIcons
import com.example.shared_note_view.attributes.NoteViewIndicators
import com.example.shared_note_view.attributes.NoteViewSizes
import com.example.shared_note_view.attributes.NoteViewSizes.Companion.initSizes

data class NoteViewAttributes(
    val colors: NoteViewColors = NoteViewColors(),
    val icons: NoteViewIcons = NoteViewIcons(),
    val sizes: NoteViewSizes = NoteViewSizes(),
    val indicators: NoteViewIndicators = NoteViewIndicators(),
    val header: NoteViewHeader = NoteViewHeader(),
    val effects: NoteViewEffects = NoteViewEffects(),
) {
    companion object {
        fun init(attributes: NoteViewAttributes, arr: TypedArray) = NoteViewAttributes(
            colors = NoteViewColors.initColors(attributes.colors, arr),
            icons = NoteViewIcons.initIcons(attributes.icons, arr),
            sizes = initSizes(attributes.sizes, arr),
            indicators = NoteViewIndicators.initIndicators(attributes.indicators, arr),
            header = NoteViewHeader.initHeader(attributes.header, arr),
            effects = NoteViewEffects.initEffects(attributes.effects, arr)
        )
    }
}
