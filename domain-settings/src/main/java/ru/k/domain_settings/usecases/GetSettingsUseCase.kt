package ru.k.domain_settings.usecases

import ru.k.domain_settings.SettingsRepository
import ru.koroutines.runSuspendCatching

class GetSettingsUseCase(
    private val repository: SettingsRepository,
) {
    operator fun invoke() = repository.settingsFlow
}
