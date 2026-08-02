package com.gitcheatsheet.app.features.about

import androidx.lifecycle.ViewModel
import com.gitcheatsheet.app.BuildConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Git Cheat Sheet — About UI state.
 */
data class AboutUiState(
    val appName: String = "Git Cheat Sheet",
    val tagline: String = "Master Git offline",
    val version: String = BuildConfig.VERSION_NAME,
    val developer: String = "Kafka",
    val githubUrl: String = "https://github.com/kafka-dev/git-cheat-sheet",
    val license: String = "MIT License",
)

/**
 * Git Cheat Sheet — About ViewModel.
 *
 * Static metadata only; kept as a ViewModel so the screen stays
 * framework-consistent with the rest of the app.
 */
class AboutViewModel : ViewModel() {
    val uiState: StateFlow<AboutUiState> = MutableStateFlow(AboutUiState()).asStateFlow()
}
