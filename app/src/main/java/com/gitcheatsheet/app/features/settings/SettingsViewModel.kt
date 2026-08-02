package com.gitcheatsheet.app.features.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gitcheatsheet.app.core.ui.theme.FontScale
import com.gitcheatsheet.app.core.ui.theme.ThemeMode
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Settings UI state.
 */
data class SettingsUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val dynamicColorEnabled: Boolean = false,
    val fontScale: FontScale = FontScale.DEFAULT,
)

/**
 * Git Cheat Sheet — Settings ViewModel.
 *
 * Exposes theme and font preferences as an immutable [StateFlow] and
 * applies changes through the repository.
 */
class SettingsViewModel(
    private val preferencesRepository: UserPreferencesRepository,
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = combine(
        preferencesRepository.themeMode,
        preferencesRepository.dynamicColorEnabled,
        preferencesRepository.fontScale,
    ) { mode, dynamic, scale ->
        SettingsUiState(
            themeMode = mode,
            dynamicColorEnabled = dynamic,
            fontScale = scale,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SettingsUiState(),
    )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { preferencesRepository.setThemeMode(mode) }
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setDynamicColorEnabled(enabled) }
    }

    fun setFontScale(scale: FontScale) {
        viewModelScope.launch { preferencesRepository.setFontScale(scale) }
    }

    fun clearSearchHistory() {
        viewModelScope.launch { preferencesRepository.clearSearchHistory() }
    }

    fun clearRecentCommands() {
        viewModelScope.launch { preferencesRepository.clearRecentCommands() }
    }

    fun clearCopyHistory() {
        viewModelScope.launch { preferencesRepository.clearCopyHistory() }
    }
}
