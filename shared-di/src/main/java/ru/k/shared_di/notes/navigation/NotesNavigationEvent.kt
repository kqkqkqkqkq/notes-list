package ru.k.shared_di.notes.navigation

interface NotesNavigationEvent {
    fun navigateToCreate(id: Long?)
    fun navigateToCreate()
}
