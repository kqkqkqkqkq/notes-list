package com.example.feature_notes.ui.settings

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature_notes.mapper.toSettings
import com.example.feature_notes.mapper.toSettingsUio
import com.example.feature_notes.models.SettingsUio
import com.example.feature_notes.ui.settings.SettingsBottomSheet.Companion.TAG
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.k.shared_di.notes.settings.SettingsModule

class SettingsViewModel(
    private val settingsModule: SettingsModule,
) : ViewModel() {

    private var _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _settingsUio = MutableStateFlow<SettingsUio?>(null)
    val settingsUio = _settingsUio.asStateFlow()

    var originalSettings: SettingsUio? = null
        private set

    init {
        observeSettings()
    }

    private fun observeSettings() {
        viewModelScope.launch {
            settingsModule.getSettingsUseCase()
                .map { it.toSettingsUio() }
                .collect { newSettings ->
                    originalSettings = newSettings
                    _settingsUio.value = newSettings
                    _error.value = null
                }
        }
    }

    fun updateSettings(onSuccess: () -> Unit) {
        viewModelScope.launch(settingsModule.dispatcherProvider.default) {
            settingsModule.updateSettingsUseCase(settingsUio.value!!.toSettings())
                .onSuccess {
                    _error.emit(null)
                    withContext(settingsModule.dispatcherProvider.main) {
                        onSuccess()
                    }
                }
                .onFailure { e ->
                    _error.emit(e.message)
                    Log.e(TAG, e.message ?: "Unknown Error")
                }
        }
    }

    fun updateStackMaxSize(stackMaxSize: Int?) {
        _settingsUio.update { currentSettings ->
            currentSettings?.copy(stackMaxSize = stackMaxSize ?: 0)
        }
        _error.value = null
    }

    fun updateStackSpacing(stackSpacing: Int?) {
        _settingsUio.update { currentSettings ->
            currentSettings?.copy(stackSpacing = stackSpacing ?: 0)
        }
        _error.value = null
    }
}
