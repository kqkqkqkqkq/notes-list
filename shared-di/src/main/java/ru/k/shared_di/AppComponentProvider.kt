package ru.k.shared_di

import android.content.Context

interface AppComponentProvider {
    fun provideAppComponent(): AppComponent
}

fun Context.provideAppComponent() = when (this) {
    is AppComponentProvider -> this.provideAppComponent()
    else -> (applicationContext as AppComponentProvider).provideAppComponent()
}
