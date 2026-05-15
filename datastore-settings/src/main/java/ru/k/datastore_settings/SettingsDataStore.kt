package ru.k.datastore_settings

import kotlinx.coroutines.flow.Flow
import ru.k.datastore_settings.entities.SettingsProtoDso

interface SettingsDataStore {
    val settingsFlow: Flow<SettingsProtoDso>
    suspend fun updateSettings(transform: (SettingsProtoDso) -> SettingsProtoDso)
}
