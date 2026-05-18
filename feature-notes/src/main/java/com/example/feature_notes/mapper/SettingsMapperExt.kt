package com.example.feature_notes.mapper

import com.example.feature_notes.models.SettingsUio
import ru.k.domain_settings.models.Settings

fun SettingsUio.toSettings() = Settings(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)

fun Settings.toSettingsUio() = SettingsUio(
    stackSpacing = stackSpacing,
    stackMaxSize = stackMaxSize,
)
