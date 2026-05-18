package ru.k.data_settings.mapper

import ru.k.data_settings.source.local.models.SettingsDso
import ru.k.datastore_settings.entities.SettingsProtoDso
import ru.k.domain_settings.models.Settings

fun SettingsDso.toSettingsProtoDso() = SettingsProtoDso(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)

fun SettingsProtoDso.toSettingsDso() = SettingsDso(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)

fun SettingsDso.toSettings() = Settings(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)

fun Settings.toSettingsDso() = SettingsDso(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)