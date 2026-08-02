package com.gitcheatsheet.app.core.ui.theme

/**
 * Git Cheat Sheet — Theme preferences.
 *
 * Small, immutable value types that describe how the user wants the app
 * to look. They are stored in Preferences DataStore and re-applied on
 * every launch.
 */

/** How the app resolves its color scheme. */
enum class ThemeMode(val label: String) {
    /** Follow the system dark/light setting. */
    SYSTEM("System"),

    /** Always use the light scheme. */
    LIGHT("Light"),

    /** Always use the dark scheme. */
    DARK("Dark"),
}

/**
 * A user-selectable font-size step. [scale] is the multiplier applied to the
 * entire type scale; [label] is shown in the settings UI.
 */
enum class FontScale(val label: String, val scale: Float) {
    SMALL("Small", 0.85f),
    DEFAULT("Default", 1f),
    LARGE("Large", 1.15f),
    EXTRA_LARGE("Extra large", 1.3f),
}
