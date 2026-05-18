package ru.k.data_settings.source.local

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.k.data_settings.mapper.toSettingsDso
import ru.k.data_settings.mapper.toSettingsProtoDso
import ru.k.data_settings.source.local.models.SettingsDso
import ru.k.datastore_settings.SettingsDataStore

class LocalSettingsDataSource(
    private val settingsDataStore: SettingsDataStore,
) : SettingsDataSource {

    override val settings: Flow<SettingsDso> =
        settingsDataStore.settingsFlow.map { it.toSettingsDso() }

    override suspend fun updateSetting(settings: SettingsDso): SettingsDso {
        var updatedSettings: SettingsDso? = null

        settingsDataStore.updateSettings {
            val newSettings = settings.toSettingsProtoDso()
            updatedSettings = newSettings.toSettingsDso()
            newSettings
        }

        return requireNotNull(updatedSettings) { "Failed to update" }
    }
}
