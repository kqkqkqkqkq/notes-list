package com.example.noteslist.feature.main.di

import com.example.noteslist.domain.notes.usecases.GetNotesSplitByDateUseCase
import com.example.noteslist.domain.notes.usecases.UpdateNoteUseCase

interface MainModule {
    val getNotesSplitByDateUseCase: GetNotesSplitByDateUseCase
    val updateNoteUseCase: UpdateNoteUseCase
}


fun MainModule(
    dependencies: MainModuleDependencies,
): MainModule = object : MainModule {

    override val getNotesSplitByDateUseCase
        get() = GetNotesSplitByDateUseCase(dependencies.noteRepository)

    override val updateNoteUseCase
        get() = UpdateNoteUseCase(dependencies.noteRepository)
}
