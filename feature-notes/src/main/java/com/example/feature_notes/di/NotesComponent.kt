package com.example.feature_notes.di

import com.example.domain_notes.usecases.GetNotesSplitByDateUseCase
import com.example.domain_notes.usecases.UpdateNoteUseCase
import com.example.feature_notes.models.NoteUio


interface NotesComponent {
    val getNotesSplitByDateUseCase: GetNotesSplitByDateUseCase
    val updateNoteUseCase: UpdateNoteUseCase
    val navigateToCreate: (NoteUio?) -> Unit // TODO("pass interface 'NotesNavigationEvent' instead of lambda")
}


fun NotesComponent(
    dependencies: NotesComponentDependencies,
): NotesComponent = object : NotesComponent {

    override val getNotesSplitByDateUseCase
        get() = GetNotesSplitByDateUseCase(dependencies.noteRepository)

    override val updateNoteUseCase
        get() = UpdateNoteUseCase(dependencies.noteRepository)

    override val navigateToCreate: (NoteUio?) -> Unit
        get() = dependencies.navigateToCreate
}
