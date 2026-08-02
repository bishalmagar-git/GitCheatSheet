package com.gitcheatsheet.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.gitcheatsheet.app.core.ui.components.AppScaffold
import com.gitcheatsheet.app.core.ui.theme.GitCheatSheetTheme
import com.gitcheatsheet.app.features.settings.ThemeController

/**
 * Git Cheat Sheet — Main activity.
 *
 * A single-activity, fully Compose app. Sets up edge-to-edge rendering,
 * the system splash screen and the theme from user preferences before
 * mounting the [AppScaffold].
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as GitCheatSheetApplication).container

        setContent {
            val themeController = ThemeController(container.preferencesRepository)
            val themeMode by themeController.themeMode.collectAsStateWithLifecycle(initialValue = com.gitcheatsheet.app.core.ui.theme.ThemeMode.SYSTEM)
            val dynamicColor by themeController.dynamicColorEnabled.collectAsStateWithLifecycle(initialValue = false)
            val fontScale by themeController.fontScale.collectAsStateWithLifecycle(initialValue = com.gitcheatsheet.app.core.ui.theme.FontScale.DEFAULT)

            GitCheatSheetTheme(
                themeMode = themeMode,
                fontScale = fontScale.scale,
                dynamicColor = dynamicColor,
            ) {
                val navController = rememberNavController()
                AppScaffold(
                    navController = navController,
                    viewModelFactory = container.viewModelFactory,
                )
            }
        }
    }
}
