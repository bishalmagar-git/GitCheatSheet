package com.gitcheatsheet.app.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Terminal

/**
 * Git Cheat Sheet — Navigation routes.
 *
 * Centralized route definitions. All routes are simple strings; detail
 * routes carry a single argument (ids are URLs-safe slugs).
 */
object Routes {
    const val HOME = "home"
    const val COMMANDS = "commands"
    const val BASICS = "basics"
    const val WORKFLOW = "workflow"
    const val WORKFLOW_DETAIL = "workflow/{id}"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val LEARN = "learn"
    const val LEARN_QUIZ = "learn/quiz"
    const val LEARN_FLASHCARDS = "learn/flashcards"
    const val LEARN_INTERVIEW = "learn/interview"
    const val LEARN_TIPS = "learn/tips"
    const val LEARN_SHORTCUTS = "learn/shortcuts"
    const val LEARN_ERRORS = "learn/errors"
    const val LEARN_ALIASES = "learn/aliases"
    const val LEARN_POSTER = "learn/poster"
    const val LEARN_COMPARISONS = "learn/comparisons"
    const val LEARN_COMPARISON_DETAIL = "learn/comparison/{id}"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
    const val LICENSES = "licenses"

    fun workflowDetail(id: String) = "workflow/$id"
    fun comparisonDetail(id: String) = "learn/comparison/$id"
}

/** Routes shown in the bottom navigation bar, in order. */
enum class TopLevelDestination(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
) {
    HOME(Routes.HOME, "Home", Icons.Rounded.Home),
    COMMANDS(Routes.COMMANDS, "Commands", Icons.Rounded.Terminal),
    LEARN(Routes.LEARN, "Learn", Icons.Rounded.School),
    FAVORITES(Routes.FAVORITES, "Favorites", Icons.Rounded.Favorite),
    SETTINGS(Routes.SETTINGS, "Settings", Icons.Rounded.Settings),
}
