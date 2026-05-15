package ru.k.data_settings.source.local

import ru.k.data_settings.source.local.models.SettingsDso

interface SettingsDataSource {
    suspend fun getSettings() : SettingsDso
    suspend fun updateSetting(settings: SettingsDso): SettingsDso
}
