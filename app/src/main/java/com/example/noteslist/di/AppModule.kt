package com.example.noteslist.di

import com.example.noteslist.feature.main.di.MainModule

interface AppModule {
    val mainModule: MainModule
}

fun AppModule(
    dependencies: AppModuleDependencies,
): AppModule = object : AppModule {

    override val mainModule: MainModule
        get() = MainModule(dependencies.mainModuleDependencies)

}
