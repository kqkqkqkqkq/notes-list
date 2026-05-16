package ru.k.domain_settings.usecases

import ru.k.domain_settings.SettingsRepository
import ru.koroutines.runSuspendCatching

class GetSettingsUseCase(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke() = runSuspendCatching {
        repository.getSettings()
    }
}
