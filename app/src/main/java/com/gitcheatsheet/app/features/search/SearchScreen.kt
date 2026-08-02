package com.gitcheatsheet.app.features.search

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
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
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.SearchField
import com.gitcheatsheet.app.core.ui.components.SectionHeader
import com.gitcheatsheet.app.core.ui.theme.AppTypography
import com.gitcheatsheet.app.domain.model.GitCommand
import com.gitcheatsheet.app.domain.model.GitConcept
import com.gitcheatsheet.app.domain.model.GitWorkflow
import com.gitcheatsheet.app.features.commands.CommandCard

/**
 * Git Cheat Sheet — Search screen.
 *
 * Global search across commands, concepts and workflows. Shows recent
 * searches when idle, and live results grouped by type while typing.
 */
@Composable
fun SearchScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: SearchViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val hasQuery = uiState.query.isNotBlank()
    val hasResults = uiState.commandResults.isNotEmpty() ||
        uiState.conceptResults.isNotEmpty() ||
        uiState.workflowResults.isNotEmpty()

    Column(modifier = Modifier.fillMaxSize()) {
        // Header with back + search field.
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close search",
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                SearchField(
                    value = uiState.query,
                    onValueChange = viewModel::setQuery,
                    placeholder = "Commands, concepts, workflows…",
                    onSearch = viewModel::submitSearch,
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        when {
            !hasQuery -> RecentSearches(uiState = uiState, viewModel = viewModel)
            !hasResults -> EmptyState(
                icon = Icons.Rounded.SearchOff,
                title = "Nothing found",
                subtitle = "No commands, concepts or workflows match \"${uiState.query.trim()}\".",
            )
            else -> SearchResults(uiState = uiState, viewModel = viewModel, navController = navController)
        }
    }
}

@Composable
private fun RecentSearches(
    uiState: SearchUiState,
    viewModel: SearchViewModel,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        if (uiState.recentSearches.isEmpty()) {
            EmptyState(
                icon = Icons.Rounded.Search,
                title = "Search everything",
                subtitle = "Find commands, concepts and workflows instantly — no internet needed.",
            )
            return@Column
        }
        SectionHeader(
            title = "Recent searches",
            subtitle = "Tap to search again",
            modifier = Modifier.padding(horizontal = 20.dp),
            trailing = {
                IconButton(onClick = viewModel::clearSearchHistory) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Clear search history",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                items = uiState.recentSearches,
                key = { it },
            ) { term ->
                GitCard(onClick = { viewModel.useRecentSearch(term) }, contentPadding = 14.dp) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.History,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = term,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResults(
    uiState: SearchUiState,
    viewModel: SearchViewModel,
    navController: NavController,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (uiState.commandResults.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Commands",
                    subtitle = "${uiState.commandResults.size} match${if (uiState.commandResults.size == 1) "" else "es"}",
                )
            }
            items(
                items = uiState.commandResults,
                key = { it.id },
            ) { command ->
                CommandCard(
                    command = command,
                    expanded = command.id in uiState.expandedIds,
                    isFavorite = command.id in uiState.favoriteCommandIds,
                    onToggleExpanded = { viewModel.toggleExpanded(command.id) },
                    onToggleFavorite = { viewModel.toggleFavorite(command.id) },
                    onCopied = { viewModel.recordCopied(command.id) },
                )
            }
        }

        if (uiState.conceptResults.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Concepts",
                    subtitle = "${uiState.conceptResults.size} match${if (uiState.conceptResults.size == 1) "" else "es"}",
                )
            }
            items(
                items = uiState.conceptResults,
                key = { it.id },
            ) { concept ->
                ConceptResultRow(concept = concept) {
                    navController.navigate(Routes.BASICS)
                }
            }
        }

        if (uiState.workflowResults.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Workflows",
                    subtitle = "${uiState.workflowResults.size} match${if (uiState.workflowResults.size == 1) "" else "es"}",
                )
            }
            items(
                items = uiState.workflowResults,
                key = { it.id },
            ) { workflow ->
                WorkflowResultRow(
                    workflow = workflow,
                    onClick = { navController.navigate(Routes.workflowDetail(workflow.id)) },
                )
            }
        }
    }
}

@Composable
private fun ConceptResultRow(
    concept: GitConcept,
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
        }
    }
}

@Composable
private fun WorkflowResultRow(
    workflow: GitWorkflow,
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
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
