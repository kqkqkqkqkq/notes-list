package com.example.feature_notes.di

import com.example.domain_notes.usecases.GetNotesSplitByDateUseCase
import com.example.domain_notes.usecases.UpdateNoteUseCase


interface NotesComponent {
    val getNotesSplitByDateUseCase: GetNotesSplitByDateUseCase
    val updateNoteUseCase: UpdateNoteUseCase
}


fun NotesComponent(
    dependencies: NotesComponentDependencies,
): NotesComponent = object : NotesComponent {

    override val getNotesSplitByDateUseCase
        get() = GetNotesSplitByDateUseCase(dependencies.noteRepository)

    override val updateNoteUseCase
        get() = UpdateNoteUseCase(dependencies.noteRepository)
}
