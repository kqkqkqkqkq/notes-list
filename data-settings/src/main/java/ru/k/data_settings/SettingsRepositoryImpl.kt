package ru.k.data_settings

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.k.data_settings.mapper.toSettings
import ru.k.data_settings.mapper.toSettingsDso
import ru.k.data_settings.source.local.SettingsDataSource
import ru.k.domain_settings.SettingsRepository
import ru.k.domain_settings.models.Settings

class SettingsRepositoryImpl(
    private val settingsDataSource: SettingsDataSource,
) : SettingsRepository {

    override val settingsFlow: Flow<Settings> = settingsDataSource.settings.map { it.toSettings() }

    override suspend fun updateSettings(settings: Settings): Settings {
        val updatedSettings =
            settingsDataSource.updateSetting(settings.toSettingsDso()).toSettings()
        println(updatedSettings)
        return updatedSettings
    }
}
