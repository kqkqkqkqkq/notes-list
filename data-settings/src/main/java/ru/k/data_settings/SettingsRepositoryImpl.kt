package ru.k.data_settings

import ru.k.data_settings.source.local.SettingsDataSource
import ru.k.domain_settings.SettingsRepository
import ru.k.domain_settings.models.Settings

class SettingsRepositoryImpl(
    private val settingsDataSource: SettingsDataSource,
) : SettingsRepository {

    override suspend fun getSettings(): Settings {
        TODO("Not yet implemented")
    }

    override suspend fun updateSettings(settings: Settings): Settings {
        TODO("Not yet implemented")
    }
}
