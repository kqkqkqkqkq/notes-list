package com.example.noteslist.mock.notes

import com.example.noteslist.feature.main.NoteUio
import kotlinx.datetime.LocalDate

object NotesMock {
    val notes = listOf(
        NoteUio(
            "Важная встреча",
            "Необходимо встретится с разрабами и представителями других команд и обсудить дальнейшие действия",
            LocalDate.parse("2026-02-09"),
            false,
            true,
        ),
        NoteUio(
            "Собака",
            "Купить новый ошейник",
            LocalDate.parse("2026-02-09"),
            false,
            false,
        ),
        NoteUio(
            "Не забыть",
            "Нужно что-то не забыть",
            LocalDate.parse("2026-02-09"),
            false,
            false,
        ),
        NoteUio(
            "База клиентов",
            "Сформировать общую базу со всеми клиентами",
            LocalDate.parse("2026-02-08"),
            false,
            false,
        ),
    )
}
