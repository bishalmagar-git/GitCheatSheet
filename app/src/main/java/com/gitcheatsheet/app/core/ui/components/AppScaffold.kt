package com.gitcheatsheet.app.core.ui.components

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.gitcheatsheet.app.core.navigation.Routes
import com.gitcheatsheet.app.core.navigation.TopLevelDestination
import com.gitcheatsheet.app.features.about.AboutScreen
import com.gitcheatsheet.app.features.about.LicensesScreen
import com.gitcheatsheet.app.features.basics.BasicsScreen
import com.gitcheatsheet.app.features.commands.CommandsScreen
import com.gitcheatsheet.app.features.favorites.FavoritesScreen
import com.gitcheatsheet.app.features.home.HomeScreen
import com.gitcheatsheet.app.features.learn.LearnHubScreen
import com.gitcheatsheet.app.features.learn.flashcards.FlashcardsScreen
import com.gitcheatsheet.app.features.learn.interview.InterviewScreen
import com.gitcheatsheet.app.features.learn.quiz.QuizScreen
import com.gitcheatsheet.app.features.learn.tips.TipsScreen
import com.gitcheatsheet.app.features.learn.tools.AliasesScreen
import com.gitcheatsheet.app.features.learn.tools.ComparisonDetailScreen
import com.gitcheatsheet.app.features.learn.tools.ComparisonsScreen
import com.gitcheatsheet.app.features.learn.tools.CommonErrorsScreen
import com.gitcheatsheet.app.features.learn.tools.CheatPosterScreen
import com.gitcheatsheet.app.features.learn.tools.ShortcutsScreen
import com.gitcheatsheet.app.features.search.SearchScreen
import com.gitcheatsheet.app.features.settings.SettingsScreen
import com.gitcheatsheet.app.features.workflow.WorkflowDetailScreen
import com.gitcheatsheet.app.features.workflow.WorkflowScreen

/**
 * Git Cheat Sheet — App scaffold.
 *
 * The single-screen shell: Scaffold with a conditional bottom navigation
 * bar (visible only on top-level destinations), a shared NavHost with
 * slide+fade transitions, and an edge-to-edge background.
 */
@Composable
fun AppScaffold(
    navController: NavHostController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showBottomBar = TopLevelDestination.entries.any { it.route == currentRoute }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                GitBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { destination ->
                        navController.navigate(destination.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            enterTransition = {
                slideInHorizontally(tween(280)) { it / 8 } + fadeIn(tween(280))
            },
            exitTransition = { fadeOut(tween(180)) },
            popEnterTransition = { fadeIn(tween(200)) },
            popExitTransition = {
                slideOutHorizontally(tween(240)) { it / 6 } + fadeOut(tween(240))
            },
        ) {
            composable(Routes.HOME) {
                HomeScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.COMMANDS) {
                CommandsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.BASICS) {
                BasicsScreen(viewModelFactory = viewModelFactory)
            }
            composable(Routes.WORKFLOW) {
                WorkflowScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(
                route = Routes.WORKFLOW_DETAIL,
                arguments = listOf(androidx.navigation.navArgument("id") { type = androidx.navigation.NavType.StringType }),
            ) { entry ->
                WorkflowDetailScreen(
                    workflowId = entry.arguments?.getString("id").orEmpty(),
                    navController = navController,
                    viewModelFactory = viewModelFactory,
                )
            }
            composable(Routes.SEARCH) {
                SearchScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.FAVORITES) {
                FavoritesScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN) {
                LearnHubScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_QUIZ) {
                QuizScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_FLASHCARDS) {
                FlashcardsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_INTERVIEW) {
                InterviewScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_TIPS) {
                TipsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_SHORTCUTS) {
                ShortcutsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_ERRORS) {
                CommonErrorsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_ALIASES) {
                AliasesScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_POSTER) {
                CheatPosterScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.LEARN_COMPARISONS) {
                ComparisonsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(
                route = Routes.LEARN_COMPARISON_DETAIL,
                arguments = listOf(androidx.navigation.navArgument("id") { type = androidx.navigation.NavType.StringType }),
            ) { entry ->
                ComparisonDetailScreen(
                    comparisonId = entry.arguments?.getString("id").orEmpty(),
                    navController = navController,
                    viewModelFactory = viewModelFactory,
                )
            }
            composable(Routes.SETTINGS) {
                SettingsScreen(navController = navController, viewModelFactory = viewModelFactory)
            }
            composable(Routes.ABOUT) {
                AboutScreen(navController = navController)
            }
            composable(Routes.LICENSES) {
                LicensesScreen(navController = navController)
            }
        }
    }
}

/** Bottom navigation bar with Material 3 NavigationBar styling. */
@Composable
private fun GitBottomBar(
    currentRoute: String?,
    onNavigate: (TopLevelDestination) -> Unit,
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 0.dp,
    ) {
        TopLevelDestination.entries.forEach { destination ->
            val selected = currentRoute == destination.route
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(destination) },
                icon = {
                    androidx.compose.material3.Icon(
                        imageVector = destination.icon,
                        contentDescription = null,
                    )
                },
                label = { Text(text = destination.label, style = MaterialTheme.typography.labelMedium) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            )
        }
    }
}
