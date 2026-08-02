package com.gitcheatsheet.app.data.repository

import com.gitcheatsheet.app.core.ui.theme.FontScale
import com.gitcheatsheet.app.core.ui.theme.ThemeMode
import com.gitcheatsheet.app.data.datastore.UserPreferencesDataSource
import com.gitcheatsheet.app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

/**
 * Git Cheat Sheet — User preferences repository (implementation).
 *
 * Thin adapter over [UserPreferencesDataSource] following the repository
 * contract. Swappable for tests; the app only ever depends on the
 * interface in [UserPreferencesRepository].
 */
class DefaultUserPreferencesRepository(
    private val dataSource: UserPreferencesDataSource,
) : UserPreferencesRepository {

    override val themeMode: Flow<ThemeMode> = dataSource.themeMode

    override val dynamicColorEnabled: Flow<Boolean> = dataSource.dynamicColorEnabled

    override val fontScale: Flow<FontScale> = dataSource.fontScale

    override val favoriteCommandIds: Flow<Set<String>> = dataSource.favoriteCommandIds

    override val favoriteConceptIds: Flow<Set<String>> = dataSource.favoriteConceptIds

    override val favoriteWorkflowIds: Flow<Set<String>> = dataSource.favoriteWorkflowIds

    override val recentCommandIds: Flow<List<String>> = dataSource.recentCommandIds

    override val copyHistoryIds: Flow<List<String>> = dataSource.copyHistoryIds

    override val recentSearches: Flow<List<String>> = dataSource.recentSearches

    override suspend fun setThemeMode(mode: ThemeMode) = dataSource.setThemeMode(mode)

    override suspend fun setDynamicColorEnabled(enabled: Boolean) = dataSource.setDynamicColorEnabled(enabled)

    override suspend fun setFontScale(scale: FontScale) = dataSource.setFontScale(scale)

    override suspend fun setCommandFavorite(id: String, favorite: Boolean) =
        dataSource.setCommandFavorite(id, favorite)

    override suspend fun setConceptFavorite(id: String, favorite: Boolean) =
        dataSource.setConceptFavorite(id, favorite)

    override suspend fun setWorkflowFavorite(id: String, favorite: Boolean) =
        dataSource.setWorkflowFavorite(id, favorite)

    override suspend fun recordCommandViewed(id: String) = dataSource.recordCommandViewed(id)

    override suspend fun recordCommandCopied(id: String) = dataSource.recordCommandCopied(id)

    override suspend fun recordSearch(term: String) = dataSource.recordSearch(term)

    override suspend fun clearSearchHistory() = dataSource.clearSearchHistory()

    override suspend fun clearRecentCommands() = dataSource.clearRecentCommands()

    override suspend fun clearCopyHistory() = dataSource.clearCopyHistory()
}
