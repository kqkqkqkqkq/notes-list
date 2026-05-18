package ru.k.shared_di.data.settings

import ru.k.data_settings.source.local.LocalSettingsDataSource
import ru.k.data_settings.source.local.SettingsDataSource
import ru.k.datastore_settings.SettingsDataStore
import ru.koroutines.provider.DispatcherProvider

internal interface SettingsDataModuleDependencies {
    val settingsDataSource: SettingsDataSource
    val dispatcherProvider: DispatcherProvider
}

internal fun SettingsDataModuleDependencies(
    settingsDataStore: SettingsDataStore,
    dispatcherProvider: DispatcherProvider,
) = object : SettingsDataModuleDependencies {
    override val settingsDataSource by lazy { LocalSettingsDataSource(settingsDataStore) }
    override val dispatcherProvider = dispatcherProvider
}
