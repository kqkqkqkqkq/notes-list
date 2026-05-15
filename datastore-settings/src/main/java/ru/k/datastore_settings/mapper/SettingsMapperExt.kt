package ru.k.datastore_settings.mapper

import ru.k.datastore_settings.SettingsProto
import ru.k.datastore_settings.entities.SettingsProtoDso

internal fun SettingsProto.toSettingsProtoDso() = SettingsProtoDso(
    stackSpacing = stackSpacing,
    stackMaxSize = stackSpacing,
)

internal fun SettingsProtoDso.toSettingsProto() = SettingsProto.newBuilder()
    .setStackSpacing(stackSpacing)
    .setStackMaxSize(stackMaxSize)
    .build()
