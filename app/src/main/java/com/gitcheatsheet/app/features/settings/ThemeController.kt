package com.gitcheatsheet.app.features.settings

import com.gitcheatsheet.app.core.ui.theme.FontScale
import com.gitcheatsheet.app.core.ui.theme.ThemeMode
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

/**
 * Git Cheat Sheet — Theme controller.
 *
 * Thin holder exposing the theme-related preference flows so the
 * activity can compose [com.gitcheatsheet.app.core.ui.theme.GitCheatSheetTheme]
 * reactively without a full ViewModel.
 */
class ThemeController(
    private val repository: UserPreferencesRepository,
) {
    val themeMode: Flow<ThemeMode> = repository.themeMode
    val dynamicColorEnabled: Flow<Boolean> = repository.dynamicColorEnabled
    val fontScale: Flow<FontScale> = repository.fontScale
}
