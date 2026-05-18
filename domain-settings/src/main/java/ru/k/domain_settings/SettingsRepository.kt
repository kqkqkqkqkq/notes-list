package ru.k.domain_settings

import kotlinx.coroutines.flow.Flow
import ru.k.domain_settings.models.Settings

interface SettingsRepository {
    val settingsFlow: Flow<Settings>
    suspend fun updateSettings(settings: Settings): Settings
}
