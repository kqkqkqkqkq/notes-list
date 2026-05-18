package com.example.noteslist.shared.ui.constants

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.char

object DateFormat {
    val FORMAT = LocalDate.Format {
        day()
        char('.')
        monthNumber()
        char('.')
        year()
    }
}
