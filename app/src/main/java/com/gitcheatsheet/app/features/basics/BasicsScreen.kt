package com.gitcheatsheet.app.features.basics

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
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
import com.gitcheatsheet.app.core.ui.components.BulletList
import com.gitcheatsheet.app.core.ui.components.CodeBlock
import com.gitcheatsheet.app.core.ui.components.EmptyState
import com.gitcheatsheet.app.core.ui.components.FavoriteButton
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.SearchField
import com.gitcheatsheet.app.domain.model.GitConcept

/**
 * Git Cheat Sheet — Basics screen.
 *
 * Every fundamental Git concept, searchable, with definition, analogy,
 * notes, common mistakes and an example in each expandable card.
 */
@Composable
fun BasicsScreen(
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: BasicsViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Git Basics",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Concepts explained simply — tap to expand",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(16.dp))
                SearchField(
                    value = uiState.query,
                    onValueChange = viewModel::setQuery,
                    placeholder = "Search concepts…",
                    onSearch = null,
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (uiState.concepts.isEmpty()) {
                EmptyState(
                    icon = Icons.Rounded.Search,
                    title = "No concepts found",
                    subtitle = "Try a different search term.",
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(
                        items = uiState.concepts,
                        key = { it.id },
                    ) { concept ->
                        ConceptCard(
                            concept = concept,
                            expanded = concept.id in uiState.expandedIds,
                            isFavorite = concept.id in uiState.favoriteIds,
                            onToggleExpanded = { viewModel.toggleExpanded(concept.id) },
                            onToggleFavorite = { viewModel.toggleFavorite(concept.id) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ConceptCard(
    concept: GitConcept,
    expanded: Boolean,
    isFavorite: Boolean,
    onToggleExpanded: () -> Unit,
    onToggleFavorite: () -> Unit,
) {
    GitCard(
        onClick = onToggleExpanded,
        containerColor = if (expanded) {
            MaterialTheme.colorScheme.surfaceContainerHigh
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
    ) {
        // Header.
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = concept.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
            )
            FavoriteButton(
                isFavorite = isFavorite,
                onToggle = onToggleFavorite,
                modifier = Modifier.size(40.dp),
            )
            Icon(
                imageVector = if (expanded) {
                    androidx.compose.material.icons.Icons.Rounded.KeyboardArrowUp
                } else {
                    androidx.compose.material.icons.Icons.Rounded.KeyboardArrowDown
                },
                contentDescription = if (expanded) "Collapse" else "Expand",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        if (expanded) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = concept.definition,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )

            concept.analogy?.let { analogy ->
                Spacer(modifier = Modifier.height(16.dp))
                ConceptCallout(
                    icon = Icons.Rounded.Lightbulb,
                    title = "Analogy",
                    text = analogy,
                )
            }

            if (concept.notes.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Key details",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                BulletList(items = concept.notes)
            }

            if (concept.commonMistakes.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Common mistakes",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.error,
                )
                Spacer(modifier = Modifier.height(4.dp))
                BulletList(items = concept.commonMistakes)
            }

            concept.example?.let { example ->
                Spacer(modifier = Modifier.height(16.dp))
                CodeBlock(
                    code = example,
                    label = "Example",
                    monoLine = false,
                )
            }
        }
    }
}

/** Tinted callout box with icon + title + body, used for analogies. */
@Composable
private fun ConceptCallout(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    text: String,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                shape = RoundedCornerShape(16.dp),
            )
            .padding(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
