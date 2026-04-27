package ru.k.shared_di.notes.list

import com.example.domain_notes.usecases.GetNotesSplitByDateUseCase
import com.example.domain_notes.usecases.UpdateNoteUseCase
import ru.k.shared_di.notes.navigation.NotesNavigationEvent

interface NotesModule {
    val getNotesSplitByDateUseCase: GetNotesSplitByDateUseCase
    val updateNoteUseCase: UpdateNoteUseCase
    val navigation: NotesNavigationEvent
}


fun NotesModule(
    dependencies: NotesModuleDependencies,
): NotesModule = object : NotesModule {

    override val getNotesSplitByDateUseCase
        get() = GetNotesSplitByDateUseCase(dependencies.noteRepository)

    override val updateNoteUseCase
        get() = UpdateNoteUseCase(dependencies.noteRepository)

    override val navigation: NotesNavigationEvent
        get() = dependencies.navigation
}
