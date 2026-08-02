package com.gitcheatsheet.app.domain.repository

import com.gitcheatsheet.app.core.ui.theme.FontScale
import com.gitcheatsheet.app.core.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow

/**
 * Git Cheat Sheet — User preferences repository contract.
 *
 * Everything the user personalizes is persisted in Preferences DataStore
 * (fully offline). The repository exposes cold [Flow]s so the UI always
 * reflects the latest value, plus suspend setters for each preference.
 */
interface UserPreferencesRepository {

    /** Chosen theme mode. */
    val themeMode: Flow<ThemeMode>

    /** Whether dynamic (wallpaper) colors are enabled. */
    val dynamicColorEnabled: Flow<Boolean>

    /** Chosen font size step. */
    val fontScale: Flow<FontScale>

    /** Ids of favorited commands. */
    val favoriteCommandIds: Flow<Set<String>>

    /** Ids of favorited concepts. */
    val favoriteConceptIds: Flow<Set<String>>

    /** Ids of favorited workflows. */
    val favoriteWorkflowIds: Flow<Set<String>>

    /** Most recently viewed command ids, newest first, capped. */
    val recentCommandIds: Flow<List<String>>

    /** Most recently copied command ids, newest first, capped. */
    val copyHistoryIds: Flow<List<String>>

    /** Search terms the user has submitted. */
    val recentSearches: Flow<List<String>>

    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun setDynamicColorEnabled(enabled: Boolean)
    suspend fun setFontScale(scale: FontScale)

    suspend fun setCommandFavorite(id: String, favorite: Boolean)
    suspend fun setConceptFavorite(id: String, favorite: Boolean)
    suspend fun setWorkflowFavorite(id: String, favorite: Boolean)

    suspend fun recordCommandViewed(id: String)
    suspend fun recordCommandCopied(id: String)
    suspend fun recordSearch(term: String)

    suspend fun clearSearchHistory()
    suspend fun clearRecentCommands()
    suspend fun clearCopyHistory()
}
