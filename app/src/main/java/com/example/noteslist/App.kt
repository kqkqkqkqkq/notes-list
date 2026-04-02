package com.example.noteslist

import android.app.Application
import com.example.noteslist.di.AppModule

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        appModule = AppModule()
    }

    companion object {
        lateinit var appModule: AppModule
    }
}
