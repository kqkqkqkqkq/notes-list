package ru.k.domain_settings.usecases

import ru.k.domain_settings.SettingsRepository
import ru.k.domain_settings.models.Settings
import ru.koroutines.runSuspendCatching

class UpdateSettingsUseCase(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(settings: Settings) = runSuspendCatching {
        repository.updateSettings(settings)
    }
}
