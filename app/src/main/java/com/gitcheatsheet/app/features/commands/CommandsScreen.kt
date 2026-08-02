package com.gitcheatsheet.app.features.commands

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.navigation.Routes
import com.gitcheatsheet.app.core.ui.components.EmptyState
import com.gitcheatsheet.app.core.ui.components.FilterChipRow
import com.gitcheatsheet.app.core.ui.components.SearchField
import com.gitcheatsheet.app.domain.model.CommandCategory
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Commands screen.
 *
 * The reference heart of the app: a category-grouped list of all
 * commands with realtime search, filter chips, a sticky category header
 * and expandable detail cards.
 */
@Composable
fun CommandsScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: CommandsViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val commands by viewModel.filteredCommands.collectAsStateWithLifecycle()

    val listState = rememberLazyListState()

    // Sticky header shows the category of the first visible item.
    val stickyCategory by remember {
        derivedStateOf {
            if (listState.firstVisibleItemIndex >= 0) {
                commands.getOrNull(listState.firstVisibleItemIndex)?.category
            } else {
                null
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header area.
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Commands",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${commands.size} commands · fully offline",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(16.dp))
                SearchField(
                    value = uiState.query,
                    onValueChange = viewModel::setQuery,
                    placeholder = "Search commands…",
                    onSearch = { navController.navigate(Routes.SEARCH) },
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Category filter chips.
            FilterChipRow(
                items = listOf("all" to "All") + viewModel.categories.map { it.name to it.label },
                selectedItem = uiState.selectedCategory?.name ?: "all",
                onItemSelected = { id ->
                    if (id == "all") {
                        viewModel.selectCategory(null)
                    } else {
                        viewModel.selectCategory(
                            CommandCategory.entries.firstOrNull { it.name == id },
                        )
                    }
                },
            )

            Spacer(modifier = Modifier.height(4.dp))

            if (commands.isEmpty()) {
                EmptyState(
                    icon = Icons.Rounded.Search,
                    title = "No commands found",
                    subtitle = "Try a different category or search term.",
                )
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Sticky header pinned at the top, showing the category of
                    // the first visible command.
                    if (uiState.selectedCategory == null && uiState.query.isBlank()) {
                        stickyHeader(key = "category-header") {
                            StickyCategoryHeader(label = stickyCategory?.label ?: "Commands")
                        }
                    }

                    items(
                        items = commands,
                        key = { it.id },
                    ) { command ->
                        CommandCard(
                            command = command,
                            expanded = command.id in uiState.expandedIds,
                            isFavorite = command.id in uiState.favoriteIds,
                            onToggleExpanded = { viewModel.toggleExpanded(command.id) },
                            onToggleFavorite = { viewModel.toggleFavorite(command.id) },
                            onCopied = { viewModel.recordCopied(command.id) },
                        )
                    }
                }
            }
        }

        // Floating search button opens the global Search screen.
        FloatingActionButton(
            onClick = { navController.navigate(Routes.SEARCH) },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 20.dp, bottom = 20.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ) {
            Icon(imageVector = Icons.Rounded.Search, contentDescription = "Search everything")
        }
    }
}

/** Sticky category label rendered while scrolling. */
@Composable
private fun StickyCategoryHeader(label: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
            )
            .padding(horizontal = 24.dp, vertical = 10.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
