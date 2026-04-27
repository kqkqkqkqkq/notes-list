package com.example.feature_notes.list.di

import com.example.domain_notes.usecases.GetNotesSplitByDateUseCase
import com.example.domain_notes.usecases.UpdateNoteUseCase
import com.example.feature_notes.list.models.NoteUio


interface NotesModule {
    val getNotesSplitByDateUseCase: GetNotesSplitByDateUseCase
    val updateNoteUseCase: UpdateNoteUseCase
    val navigateToCreate: (NoteUio?) -> Unit // TODO("pass interface 'NotesNavigationEvent' instead of lambda")
}


fun NotesModule(
    dependencies: NotesModuleDependencies,
): NotesModule = object : NotesModule {

    override val getNotesSplitByDateUseCase
        get() = GetNotesSplitByDateUseCase(dependencies.noteRepository)

    override val updateNoteUseCase
        get() = UpdateNoteUseCase(dependencies.noteRepository)

    override val navigateToCreate: (NoteUio?) -> Unit
        get() = dependencies.navigateToCreate
}
