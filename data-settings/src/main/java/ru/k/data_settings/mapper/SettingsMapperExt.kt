package ru.k.data_settings.mapper

import ru.k.data_settings.source.local.models.SettingsDso
import ru.k.datastore_settings.entities.SettingsProtoDso

fun SettingsDso.toSettingsProtoDso() = SettingsProtoDso(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)

fun SettingsProtoDso.toSettingsDso() = SettingsDso(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)
