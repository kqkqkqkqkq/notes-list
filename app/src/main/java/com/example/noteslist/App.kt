package com.example.noteslist

import android.app.Application
import com.example.noteslist.navigation.NotesNavigator
import com.github.terrakok.cicerone.Cicerone
import ru.k.shared_di.AppComponent
import ru.k.shared_di.AppComponentProvider

class App : Application(), AppComponentProvider {

    private val cicerone = Cicerone.create()
    val router get() = cicerone.router
    val navigatorHolder get() = cicerone.getNavigatorHolder()

    private lateinit var appComponent: AppComponent

    override fun provideAppComponent() = appComponent

    private val notesNavigator = NotesNavigator(router)

    override fun onCreate() {
        super.onCreate()
        appComponent = AppComponent(this, notesNavigator)
        INSTANCE = this
    }

    companion object {
        lateinit var INSTANCE: App
            private set
    }
}
