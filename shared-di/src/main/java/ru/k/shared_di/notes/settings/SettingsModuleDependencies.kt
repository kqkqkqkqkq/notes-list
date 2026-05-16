package ru.k.shared_di.notes.settings

import ru.k.domain_settings.SettingsRepository
import ru.koroutines.provider.DispatcherProvider

interface SettingsModuleDependencies {
    val settingsRepository: SettingsRepository
    val dispatcherProvider: DispatcherProvider
}

internal fun SettingsModuleDependencies(
    settingsRepository: SettingsRepository,
    dispatcherProvider: DispatcherProvider,
): SettingsModuleDependencies = object : SettingsModuleDependencies {
    override val settingsRepository = settingsRepository
    override val dispatcherProvider = dispatcherProvider
}
