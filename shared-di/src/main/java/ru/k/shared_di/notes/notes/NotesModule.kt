package ru.k.shared_di.notes.notes

import com.example.domain_notes.usecases.DeleteNoteUseCase
import com.example.domain_notes.usecases.GetNotesUseCase
import com.example.domain_notes.usecases.SplitNotesByDateUseCase
import com.example.domain_notes.usecases.UpdateNoteUseCase
import ru.k.shared_di.notes.navigation.NotesNavigationEvent
import ru.koroutines.provider.DispatcherProvider

interface NotesModule {
    val getNotesUseCase: GetNotesUseCase
    val splitNotesByDateUseCase: SplitNotesByDateUseCase
    val updateNoteUseCase: UpdateNoteUseCase
    val deleteNoteUseCase: DeleteNoteUseCase
    val dispatcherProvider: DispatcherProvider
    val navigation: NotesNavigationEvent
}


internal fun NotesModule(
    dependencies: NotesModuleDependencies,
): NotesModule = object : NotesModule {
    override val getNotesUseCase: GetNotesUseCase
        get() = GetNotesUseCase(dependencies.noteRepository)
    override val splitNotesByDateUseCase
        get() = SplitNotesByDateUseCase()
    override val updateNoteUseCase
        get() = UpdateNoteUseCase(dependencies.noteRepository)
    override val deleteNoteUseCase: DeleteNoteUseCase
        get() = DeleteNoteUseCase(dependencies.noteRepository)
    override val dispatcherProvider = dependencies.dispatcherProvider
    override val navigation = dependencies.navigation
}
