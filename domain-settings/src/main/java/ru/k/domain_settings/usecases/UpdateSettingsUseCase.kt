package ru.k.domain_settings.usecases

import ru.k.domain_settings.SettingsRepository
import ru.k.domain_settings.models.Settings
import ru.koroutines.runSuspendCatching

class UpdateSettingsUseCase(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(settings: Settings) = runSuspendCatching {
        check(settings.stackMaxSize > 1) { "Stack max size must be bigger than 1" }
        check(settings.stackMaxSize < 5) { "Stack max size must be less than 5" }
        check(settings.stackSpacing >= 0) { "Stack spacing must be positive" }
        repository.updateSettings(settings)
    }
}
