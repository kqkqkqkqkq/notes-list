package ru.k.shared_di.notes.create

import com.example.domain_notes.usecases.CreateNoteUseCase
import com.example.domain_notes.usecases.GetNoteByIdUseCase
import com.example.domain_notes.usecases.UpdateNoteUseCase
import ru.k.shared_di.notes.navigation.CreateNoteNavigationEvent
import ru.koroutines.provider.DispatcherProvider

interface CreateNoteModule {
    val createNoteUseCase: CreateNoteUseCase
    val getNoteByIdUseCase: GetNoteByIdUseCase
    val dispatcherProvider: DispatcherProvider
    val navigation: CreateNoteNavigationEvent
}

fun CreateNoteModule(
    dependencies: CreateNoteModuleDependencies,
) = object : CreateNoteModule {
    override val createNoteUseCase: CreateNoteUseCase
        get() = CreateNoteUseCase(dependencies.noteRepository)
    override val getNoteByIdUseCase: GetNoteByIdUseCase
        get() = GetNoteByIdUseCase(dependencies.noteRepository)
    override val dispatcherProvider = dependencies.dispatcherProvider
    override val navigation = dependencies.navigation
}
