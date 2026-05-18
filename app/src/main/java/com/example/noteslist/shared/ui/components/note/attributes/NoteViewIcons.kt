package com.example.noteslist.shared.ui.components.note.attributes

import android.content.res.TypedArray
import com.example.noteslist.R

data class NoteViewIcons(
    val pin: Int = R.drawable.ic_pin_fill,
    val unpin: Int = R.drawable.ic_pin,
) {
    companion object {
        fun initIcons(icons: NoteViewIcons, arr: TypedArray) = NoteViewIcons(
            pin = arr.getResourceId(
                R.styleable.NoteView_notePinIcon,
                icons.pin,
            ),
            unpin = arr.getResourceId(
                R.styleable.NoteView_noteUnpinIcon,
                icons.unpin,
            ),
        )
    }
}
