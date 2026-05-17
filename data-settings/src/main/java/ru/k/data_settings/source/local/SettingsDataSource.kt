package ru.k.data_settings.source.local

import kotlinx.coroutines.flow.Flow
import ru.k.data_settings.source.local.models.SettingsDso

interface SettingsDataSource {
    val settings: Flow<SettingsDso>
    suspend fun updateSetting(settings: SettingsDso): SettingsDso
}
