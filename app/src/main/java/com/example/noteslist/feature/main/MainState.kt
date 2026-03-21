package com.example.noteslist.feature.main

sealed class MainState {
    object Initial: MainState()
    object Loading: MainState()
    data class Error(val message: String): MainState()
    data class Content(val content: MainContent): MainState()
}
