package ru.k.data_settings.source.local

import ru.k.data_settings.source.local.models.SettingsDso
import ru.k.datastore_settings.SettingsDataStore

class LocalSettingsDataSource(
    private val settingsDataStore: SettingsDataStore,
) : SettingsDataSource {
    override suspend fun getSettings(): SettingsDso {
        TODO("Not yet implemented")
    }

    override suspend fun updateSetting(settings: SettingsDso): SettingsDso {
        TODO("Not yet implemented")
    }

}
