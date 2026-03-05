package com.example.noteslist.mock

import com.example.noteslist.shared.ui.components.note.NoteViewData
import kotlinx.datetime.LocalDate

object NotesMock {
    val notes = listOf(
        NoteViewData(
            "",
            "",
            LocalDate.parse("2021-03-27"),
        ),
    )
}
