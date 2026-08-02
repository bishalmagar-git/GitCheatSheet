package com.gitcheatsheet.app.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.gitcheatsheet.app.core.ui.theme.FontScale
import com.gitcheatsheet.app.core.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Git Cheat Sheet — Preferences DataStore.
 *
 * The single persistence layer: favorites, theme, font size, recents,
 * copy history and search history. Everything stays on-device; there is
 * no network access anywhere in the app.
 *
 * All values are plain sets/lists of strings or primitives — no database,
 * no serialization runtime needed.
 */
private val Context.userPreferencesDataStore by preferencesDataStore(name = "user_preferences")

/** Maximum number of recent commands kept. */
const val MAX_RECENTS = 12

/** Maximum number of copied commands kept. */
const val MAX_COPY_HISTORY = 12

/** Maximum number of recent searches kept. */
const val MAX_SEARCH_HISTORY = 8

/** Maximum size of any stored string set, to keep writes small. */
private const val MAX_FAVORITES = 200

class UserPreferencesDataSource(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        val FONT_SCALE = stringPreferencesKey("font_scale")
        val FAV_COMMANDS = stringSetPreferencesKey("fav_commands")
        val FAV_CONCEPTS = stringSetPreferencesKey("fav_concepts")
        val FAV_WORKFLOWS = stringSetPreferencesKey("fav_workflows")
        val RECENT_COMMANDS = stringSetPreferencesKey("recent_commands")
        val RECENT_COMMAND_ORDER = stringSetPreferencesKey("recent_commands_order")
        val COPY_HISTORY = stringSetPreferencesKey("copy_history")
        val COPY_HISTORY_ORDER = stringSetPreferencesKey("copy_history_order")
        val RECENT_SEARCHES = stringSetPreferencesKey("recent_searches")
        val RECENT_SEARCH_ORDER = stringSetPreferencesKey("recent_searches_order")
    }

    // ---- Theme -------------------------------------------------------------

    val themeMode: Flow<ThemeMode> = context.userPreferencesDataStore.data.map { prefs ->
        val raw = prefs[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name
        ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.SYSTEM
    }

    val dynamicColorEnabled: Flow<Boolean> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[Keys.DYNAMIC_COLOR] ?: false
    }

    val fontScale: Flow<FontScale> = context.userPreferencesDataStore.data.map { prefs ->
        val raw = prefs[Keys.FONT_SCALE] ?: FontScale.DEFAULT.name
        FontScale.entries.firstOrNull { it.name == raw } ?: FontScale.DEFAULT
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.userPreferencesDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setDynamicColorEnabled(enabled: Boolean) {
        context.userPreferencesDataStore.edit { it[Keys.DYNAMIC_COLOR] = enabled }
    }

    suspend fun setFontScale(scale: FontScale) {
        context.userPreferencesDataStore.edit { it[Keys.FONT_SCALE] = scale.name }
    }

    // ---- Favorites -----------------------------------------------------------

    val favoriteCommandIds: Flow<Set<String>> =
        context.userPreferencesDataStore.data.map { it[Keys.FAV_COMMANDS] ?: emptySet() }

    val favoriteConceptIds: Flow<Set<String>> =
        context.userPreferencesDataStore.data.map { it[Keys.FAV_CONCEPTS] ?: emptySet() }

    val favoriteWorkflowIds: Flow<Set<String>> =
        context.userPreferencesDataStore.data.map { it[Keys.FAV_WORKFLOWS] ?: emptySet() }

    suspend fun setCommandFavorite(id: String, favorite: Boolean) = updateFavorite(Keys.FAV_COMMANDS, id, favorite)

    suspend fun setConceptFavorite(id: String, favorite: Boolean) = updateFavorite(Keys.FAV_CONCEPTS, id, favorite)

    suspend fun setWorkflowFavorite(id: String, favorite: Boolean) = updateFavorite(Keys.FAV_WORKFLOWS, id, favorite)

    private suspend fun updateFavorite(
        key: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
        id: String,
        favorite: Boolean,
    ) {
        context.userPreferencesDataStore.edit { prefs ->
            val current = prefs[key] ?: emptySet()
            val updated = if (favorite) {
                (current + id).take(MAX_FAVORITES).toSet()
            } else {
                current - id
            }
            prefs[key] = updated
        }
    }

    // ---- Ordered history (recents, copy history, searches) --------------------

    /**
     * Ordered history is stored as a pair of sets: the ids plus a monotonically
     * increasing "tick" per id for ordering. Sets keep DataStore writes cheap
     * and idempotent.
     */

    val recentCommandIds: Flow<List<String>> = orderedList(Keys.RECENT_COMMANDS, Keys.RECENT_COMMAND_ORDER)

    val copyHistoryIds: Flow<List<String>> = orderedList(Keys.COPY_HISTORY, Keys.COPY_HISTORY_ORDER)

    val recentSearches: Flow<List<String>> = orderedList(Keys.RECENT_SEARCHES, Keys.RECENT_SEARCH_ORDER)

    private fun orderedList(
        setKey: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
        orderKey: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
    ): Flow<List<String>> = context.userPreferencesDataStore.data.map { prefs ->
        val ids = prefs[setKey].orEmpty()
        val order = prefs[orderKey].orEmpty()
        ids.sortedByDescending { id -> order.firstOrNull { it.startsWith("$id=") }?.substringAfter("=")?.toLongOrNull() ?: 0L }
    }

    private suspend fun recordOrdered(
        setKey: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
        orderKey: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
        id: String,
        max: Int,
    ) {
        context.userPreferencesDataStore.edit { prefs ->
            val tick = System.currentTimeMillis()
            val ids = prefs[setKey] ?: emptySet()
            val order = (prefs[orderKey] ?: emptySet())
                .filterNot { it.startsWith("$id=") }
                .toSet() + "$id=$tick"
            val kept = (ids + id).take(max).toSet()
            prefs[setKey] = kept
            prefs[orderKey] = order
        }
    }

    suspend fun recordCommandViewed(id: String) = recordOrdered(Keys.RECENT_COMMANDS, Keys.RECENT_COMMAND_ORDER, id, MAX_RECENTS)

    suspend fun recordCommandCopied(id: String) = recordOrdered(Keys.COPY_HISTORY, Keys.COPY_HISTORY_ORDER, id, MAX_COPY_HISTORY)

    suspend fun recordSearch(term: String) {
        val normalized = term.trim()
        if (normalized.isEmpty()) return
        recordOrdered(Keys.RECENT_SEARCHES, Keys.RECENT_SEARCH_ORDER, normalized, MAX_SEARCH_HISTORY)
    }

    suspend fun clearSearchHistory() = clearKey(Keys.RECENT_SEARCHES, Keys.RECENT_SEARCH_ORDER)

    suspend fun clearRecentCommands() = clearKey(Keys.RECENT_COMMANDS, Keys.RECENT_COMMAND_ORDER)

    suspend fun clearCopyHistory() = clearKey(Keys.COPY_HISTORY, Keys.COPY_HISTORY_ORDER)

    private suspend fun clearKey(
        setKey: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
        orderKey: androidx.datastore.preferences.core.Preferences.Key<Set<String>>,
    ) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs.remove(setKey)
            prefs.remove(orderKey)
        }
    }
}
