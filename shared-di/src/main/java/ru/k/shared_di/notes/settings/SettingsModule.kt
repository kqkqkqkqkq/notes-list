package ru.k.shared_di.notes.settings

import ru.k.domain_settings.usecases.GetSettingsUseCase
import ru.k.domain_settings.usecases.UpdateSettingsUseCase
import ru.koroutines.provider.DispatcherProvider

interface SettingsModule {
    val getSettingsUseCase: GetSettingsUseCase
    val updateSettingsUseCase: UpdateSettingsUseCase
    val dispatcherProvider: DispatcherProvider
}

internal fun SettingsModule(
    dependencies: SettingsModuleDependencies,
): SettingsModule = object : SettingsModule {
    override val getSettingsUseCase: GetSettingsUseCase
        get() = GetSettingsUseCase(dependencies.settingsRepository)
    override val updateSettingsUseCase: UpdateSettingsUseCase
        get() = UpdateSettingsUseCase(dependencies.settingsRepository)
    override val dispatcherProvider = dependencies.dispatcherProvider
}
