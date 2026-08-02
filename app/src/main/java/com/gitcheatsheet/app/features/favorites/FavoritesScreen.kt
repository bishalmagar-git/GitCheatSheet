package com.gitcheatsheet.app.features.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.navigation.Routes
import com.gitcheatsheet.app.core.ui.components.EmptyState
import com.gitcheatsheet.app.core.ui.components.FavoriteButton
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.SectionHeader
import com.gitcheatsheet.app.domain.model.GitConcept
import com.gitcheatsheet.app.domain.model.GitWorkflow
import com.gitcheatsheet.app.features.commands.CommandCard

/**
 * Git Cheat Sheet — Favorites screen.
 *
 * All saved commands, concepts and workflows in one place, each with a
 * one-tap heart to remove.
 */
@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: FavoritesViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val isEmpty = uiState.favoriteCommands.isEmpty() &&
        uiState.favoriteConcepts.isEmpty() &&
        uiState.favoriteWorkflows.isEmpty()

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Favorites",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Your saved commands, concepts and workflows",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (isEmpty) {
            EmptyState(
                icon = Icons.Rounded.Favorite,
                title = "No favorites yet",
                subtitle = "Tap the heart on any command, concept or workflow to save it here.",
            )
            return@Column
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (uiState.favoriteCommands.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "Commands",
                        subtitle = "${uiState.favoriteCommands.size} saved",
                    )
                }
                items(
                    items = uiState.favoriteCommands,
                    key = { it.id },
                ) { command ->
                    CommandCard(
                        command = command,
                        expanded = command.id in uiState.expandedIds,
                        isFavorite = true,
                        onToggleExpanded = { viewModel.toggleExpanded(command.id) },
                        onToggleFavorite = { viewModel.toggleCommandFavorite(command.id) },
                        onCopied = { viewModel.recordCopied(command.id) },
                    )
                }
            }

            if (uiState.favoriteConcepts.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "Concepts",
                        subtitle = "${uiState.favoriteConcepts.size} saved",
                    )
                }
                items(
                    items = uiState.favoriteConcepts,
                    key = { it.id },
                ) { concept ->
                    FavoriteConceptRow(
                        concept = concept,
                        onRemove = { viewModel.toggleConceptFavorite(concept.id) },
                        onClick = { navController.navigate(Routes.BASICS) },
                    )
                }
            }

            if (uiState.favoriteWorkflows.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "Workflows",
                        subtitle = "${uiState.favoriteWorkflows.size} saved",
                    )
                }
                items(
                    items = uiState.favoriteWorkflows,
                    key = { it.id },
                ) { workflow ->
                    FavoriteWorkflowRow(
                        workflow = workflow,
                        onRemove = { viewModel.toggleWorkflowFavorite(workflow.id) },
                        onClick = { navController.navigate(Routes.workflowDetail(workflow.id)) },
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoriteConceptRow(
    concept: GitConcept,
    onRemove: () -> Unit,
    onClick: () -> Unit,
) {
    GitCard(onClick = onClick, contentPadding = 14.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Rounded.MenuBook,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = concept.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = concept.definition,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                )
            }
            FavoriteButton(
                isFavorite = true,
                onToggle = onRemove,
                modifier = Modifier.size(40.dp),
            )
        }
    }
}

@Composable
private fun FavoriteWorkflowRow(
    workflow: GitWorkflow,
    onRemove: () -> Unit,
    onClick: () -> Unit,
) {
    GitCard(onClick = onClick, contentPadding = 14.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Rounded.AccountTree,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = workflow.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = workflow.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                )
            }
            FavoriteButton(
                isFavorite = true,
                onToggle = onRemove,
                modifier = Modifier.size(40.dp),
            )
        }
    }
}
