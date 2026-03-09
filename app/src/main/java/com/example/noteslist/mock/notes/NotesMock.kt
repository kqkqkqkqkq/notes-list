package com.example.noteslist.mock.notes

import com.example.noteslist.feature.main.NoteUio
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

object NotesMock {
    val notes = listOf(
        NoteUio(
            0,
            "Важная встреча",
            "Необходимо встретится с разрабами и представителями других команд и обсудить дальнейшие действия",
            LocalDateTime.parse("2026-02-09T14:25:30"),
            false,
            true,
        ),
        NoteUio(
            1,
            "Собака",
            "Купить новый ошейник",
            LocalDateTime.parse("2026-02-09T14:25:35"),
            false,
            false,
        ),
        NoteUio(
            2,
            "Не забыть",
            "Нужно что-то не забыть",
            LocalDateTime.parse("2026-02-09T14:25:40"),
            false,
            false,
        ),
        NoteUio(
            3,
            "База клиентов",
            "Сформировать общую базу со всеми клиентами",
            LocalDateTime.parse("2026-02-08T14:25:45"),
            false,
            false,
        ),
    )
}
