package ru.k.shared_di.data.settings

import ru.k.data_settings.SettingsRepositoryImpl
import ru.k.domain_settings.SettingsRepository
import ru.k.shared_di.data.note.NoteDataModuleDependencies

interface SettingsDataModule {
    val settingsRepository: SettingsRepository
}

internal fun SettingsDataModule(
    dependencies: SettingsDataModuleDependencies
): SettingsDataModule = object : SettingsDataModule {
    override val settingsRepository = SettingsRepositoryImpl(dependencies.settingsDataSource)
}
