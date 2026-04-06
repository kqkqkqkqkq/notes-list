package com.example.data_notes.mock

import com.example.data_notes.source.local.entities.NoteDbo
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
            true,
        ),
        NoteDbo(
            5,
            "Заметка 5",
            "Описание",
            LocalDateTime.parse("2026-02-09T14:25:45"),
            false,
            true,
        ),
        NoteDbo(
            6,
            "Заметка 6",
            "Описание",
            LocalDateTime.parse("2026-02-09T14:25:45"),
            false,
            false,
        ),
        NoteDbo(
            7,
            "Заметка 7",
            "Описание",
            LocalDateTime.parse("2026-02-09T14:25:45"),
            false,
            false,
        ),
        NoteDbo(
            9,
            "Заметка 9 с очень очень очень очень очень длинным текстом, который обрежется",
            "Очень большое описание замтки 8, которая будет отображаться не полностью и скрываться вторая строка",
            LocalDateTime.parse("2026-02-07T14:25:45"),
            false,
            true,
        ),
    )
}
