package com.example.feature_notes.list

sealed class MainState {
    object Initial: MainState()
    object Loading: MainState()
    data class Error(val message: String?): MainState()
    data class Content(val content: MainContent): MainState()
}
