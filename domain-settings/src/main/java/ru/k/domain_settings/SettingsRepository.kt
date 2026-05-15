package ru.k.domain_settings

import ru.k.domain_settings.models.Settings

interface SettingsRepository {
    suspend fun getSettings(): Settings
    suspend fun updateSettings(settings: Settings): Settings
}
