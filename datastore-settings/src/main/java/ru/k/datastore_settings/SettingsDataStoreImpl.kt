package ru.k.datastore_settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.k.datastore_settings.entities.SettingsProtoDso
import ru.k.datastore_settings.mapper.toSettingsProtoDso
import ru.k.datastore_settings.mapper.toSettingsProto

class SettingsDataStoreImpl(
    private val context: Context,
) : SettingsDataStore {
    private val Context.settingsStore: DataStore<SettingsProto> by dataStore(
        fileName = SETTINGS_DATASTORE_NAME,
        serializer = SettingsSerializer,
    )

    override val settingsFlow: Flow<SettingsProtoDso> =
        context.settingsStore.data.map { it.toSettingsProtoDso() }

    override suspend fun updateSettings(transform: (SettingsProtoDso) -> SettingsProtoDso) {
        context.settingsStore.updateData { currentSettings ->
            transform(currentSettings.toSettingsProtoDso()).toSettingsProto()
        }
    }

    companion object {
        const val SETTINGS_DATASTORE_NAME = "settings.proto"
    }
}

