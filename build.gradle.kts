/**
 * Git Cheat Sheet — Root build script.
 *
 * Only declares the plugin versions (via the version catalog) and applies
 * nothing to the root project itself. The Android application module is
 * configured in `app/build.gradle.kts`.
 */
// Root build file — declares the plugin versions applied in settings.
//
// NOTE: the build directory lives on the Linux filesystem. This project
// is developed from WSL on a Windows-mounted drive (/mnt/c), where
// drvfs rejects some atomic file operations ("Operation not permitted").
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// Redirect all build outputs to the Linux filesystem (see note above).
layout.buildDirectory.set(file("/home/kafka/.gradle-builds/GitCheatSheet/root"))
