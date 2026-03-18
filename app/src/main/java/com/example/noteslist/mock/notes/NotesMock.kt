package com.example.noteslist.mock.notes

import com.example.noteslist.core.notes.entities.NoteDbo
import com.example.noteslist.feature.main.models.NoteUio
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

object NotesMock {
    val notes = mutableListOf(
        NoteDbo(
            0,
            "Важная встреча",
            "Необходимо встретится с разрабами и представителями других команд и обсудить дальнейшие действия",
            LocalDateTime.parse("2026-02-09T14:25:30"),
            false,
            true,
        ),
        NoteDbo(
            1,
            "Собака",
            "Купить новый ошейник",
            LocalDateTime.parse("2026-02-09T14:25:35"),
            false,
            false,
        ),
        NoteDbo(
            2,
            "Не забыть",
            "Нужно что-то не забыть",
            LocalDateTime.parse("2026-02-09T14:25:40"),
            false,
            false,
        ),
        NoteDbo(
            3,
            "База клиентов",
            "Сформировать общую базу со всеми клиентами",
            LocalDateTime.parse("2026-02-08T14:25:45"),
            false,
            false,
        ),
    )
}
