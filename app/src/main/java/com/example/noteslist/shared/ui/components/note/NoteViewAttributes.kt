package com.example.noteslist.shared.ui.components.note

import android.content.res.TypedArray
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewColors
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewColors.Companion.initColors
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewEffects
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewEffects.Companion.initEffects
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewHeader
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewHeader.Companion.initHeader
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewIcons
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewIcons.Companion.initIcons
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewIndicators
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewIndicators.Companion.initIndicators
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewSizes
import com.example.noteslist.shared.ui.components.note.attributes.NoteViewSizes.Companion.initSizes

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
            colors = initColors(attributes.colors, arr),
            icons = initIcons(attributes.icons, arr),
            sizes = initSizes(attributes.sizes, arr),
            indicators = initIndicators(attributes.indicators, arr),
            header = initHeader(attributes.header, arr),
            effects = initEffects(attributes.effects, arr)
        )
    }
}
