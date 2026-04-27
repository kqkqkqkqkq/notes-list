package com.example.noteslist

import android.app.Application
import com.example.noteslist.di.AppComponent
import com.github.terrakok.cicerone.Cicerone
import com.github.terrakok.cicerone.NavigatorHolder
import com.github.terrakok.cicerone.Router

class App : Application() {

    private val cicerone = Cicerone.create()

    val router: Router
        get() = cicerone.router
    val navigatorHolder: NavigatorHolder
        get() = cicerone.getNavigatorHolder()

    override fun onCreate() {
        super.onCreate()
        appComponent = AppComponent(this)
        INSTANCE = this
    }

    companion object {
        lateinit var appComponent: AppComponent
            private set
        lateinit var INSTANCE: App
            private set
    }
}
