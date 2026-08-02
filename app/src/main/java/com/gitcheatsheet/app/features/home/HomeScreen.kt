package com.gitcheatsheet.app.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.navigation.Routes
import com.gitcheatsheet.app.core.ui.components.CopyButton
import com.gitcheatsheet.app.core.ui.components.FavoriteButton
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.GitLogo
import com.gitcheatsheet.app.core.ui.components.IconChip
import com.gitcheatsheet.app.core.ui.components.SectionHeader
import com.gitcheatsheet.app.core.ui.theme.AppTypography
import com.gitcheatsheet.app.core.ui.theme.GitOrange
import com.gitcheatsheet.app.core.ui.theme.WarmOrange
import com.gitcheatsheet.app.core.ui.theme.WarmWhite
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.features.commands.CommandDetailSheet

/**
 * Git Cheat Sheet — Home screen.
 *
 * Landing page: hero, quick-launch feature grid, the Command of the Day,
 * a shuffleable random tip and recently viewed commands.
 */
@Composable
fun HomeScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: HomeViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var selectedCommand by remember { mutableStateOf<GitCommand?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { HeroCard(uiState = uiState) }

        item {
            SectionHeader(
                title = "Explore",
                subtitle = "Jump anywhere — everything is offline",
            )
        }

        item { FeatureGrid(navController = navController) }

        uiState.commandOfTheDay?.let { command ->
            item {
                SectionHeader(
                    title = "Command of the Day",
                    subtitle = command.category.label,
                )
            }
            item {
                CommandOfTheDayCard(
                    command = command,
                    isFavorite = command.id in uiState.favoriteCommandIds,
                    onOpen = { selectedCommand = command },
                    onToggleFavorite = { viewModel.toggleFavorite(command.id) },
                    onCopied = { viewModel.recordCopied(command.id) },
                )
            }
        }

        item {
            SectionHeader(
                title = "Random Tip",
                subtitle = "A nugget of Git wisdom",
                trailing = {
                    IconButton(onClick = viewModel::shuffleTip) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Shuffle tip",
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                },
            )
        }
        item {
            GitCard {
                Text(
                    text = uiState.randomTip?.text.orEmpty(),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        if (uiState.recentCommands.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Recently viewed",
                    subtitle = "Tap to open the full reference",
                )
            }
            items(
                count = uiState.recentCommands.size,
                key = { uiState.recentCommands[it].id },
            ) { index ->
                val command = uiState.recentCommands[index]
                RecentCommandRow(
                    command = command,
                    onClick = { selectedCommand = command },
                    onCopied = { viewModel.recordCopied(command.id) },
                )
            }
        }

        item { Footer() }
    }

    // Full reference for any command tapped on this screen.
    selectedCommand?.let { command ->
        CommandDetailSheet(
            command = command,
            isFavorite = command.id in uiState.favoriteCommandIds,
            onDismiss = { selectedCommand = null },
            onToggleFavorite = { viewModel.toggleFavorite(command.id) },
            onCopied = {
                viewModel.recordCopied(command.id)
                viewModel.recordViewed(command.id)
            },
        )
    }
}

/** Feature shortcuts: icons, titles and the routes they open. */
private data class HomeFeature(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String,
)

private val homeFeatures = listOf(
    HomeFeature("Commands", "293 reference commands", Icons.Rounded.Terminal, Routes.COMMANDS),
    HomeFeature("Git Basics", "Concepts, explained", Icons.Rounded.MenuBook, Routes.BASICS),
    HomeFeature("Workflow", "Git flow, guided", Icons.Rounded.AccountTree, Routes.WORKFLOW),
    HomeFeature("Learn", "Quiz, flashcards & more", Icons.Rounded.School, Routes.LEARN),
    HomeFeature("Favorites", "Your saved commands", Icons.Rounded.Favorite, Routes.FAVORITES),
    HomeFeature("Search", "Find anything", Icons.Rounded.Search, Routes.SEARCH),
)

@Composable
private fun HeroCard(uiState: HomeUiState) {
    val brush = Brush.linearGradient(listOf(GitOrange, WarmOrange))
    GitCard(
        containerColor = MaterialTheme.colorScheme.primary,
        cornerRadius = 24.dp,
        elevation = 6.dp,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            GitLogo(color = WarmWhite, modifier = Modifier.size(56.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Git Cheat Sheet",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = WarmWhite,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Master Git — 100% offline",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmWhite.copy(alpha = 0.9f),
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            HeroChip(text = "${uiState.totalCommands} commands")
            HeroChip(text = "${uiState.totalConcepts} concepts")
            HeroChip(text = "${uiState.totalWorkflows} workflows")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "No ads · No tracking · No internet needed",
            style = MaterialTheme.typography.labelMedium,
            color = WarmWhite.copy(alpha = 0.85f),
        )
    }
}

@Composable
private fun HeroChip(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(WarmWhite.copy(alpha = 0.18f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = WarmWhite,
        )
    }
}

@Composable
private fun FeatureGrid(navController: NavController) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        homeFeatures.chunked(2).forEach { rowFeatures ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                rowFeatures.forEach { feature ->
                    FeatureCard(
                        feature = feature,
                        onClick = { navController.navigate(feature.route) },
                        modifier = Modifier.weight(1f),
                    )
                }
                if (rowFeatures.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(
    feature: HomeFeature,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GitCard(
        onClick = onClick,
        modifier = modifier,
        contentPadding = 16.dp,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = feature.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(22.dp),
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = feature.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = feature.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
        )
    }
}

@Composable
private fun CommandOfTheDayCard(
    command: GitCommand,
    isFavorite: Boolean,
    onOpen: () -> Unit,
    onToggleFavorite: () -> Unit,
    onCopied: () -> Unit,
) {
    GitCard(
        onClick = onOpen,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = command.syntax.firstOrNull() ?: command.name,
                    style = AppTypography.codeBody,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = command.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            CopyButton(onClick = onCopied, copied = false)
            FavoriteButton(isFavorite = isFavorite, onToggle = onToggleFavorite)
        }
    }
}

@Composable
private fun RecentCommandRow(
    command: GitCommand,
    onClick: () -> Unit,
    onCopied: () -> Unit,
) {
    GitCard(
        onClick = onClick,
        contentPadding = 16.dp,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = command.syntax.firstOrNull() ?: command.name,
                    style = AppTypography.codeBody,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = command.category.label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            CopyButton(onClick = onCopied, copied = false)
        }
    }
}

@Composable
private fun Footer() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        IconChip(
            icon = Icons.Rounded.AutoAwesome,
            label = "Works offline · No ads · No tracking",
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Git Cheat Sheet v1.0",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
