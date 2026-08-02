package com.gitcheatsheet.app.features.learn.tools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.ui.components.DetailTopBar
import com.gitcheatsheet.app.core.ui.components.EmptyState
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.theme.AppTypography
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Cheat Poster screen.
 *
 * The twenty-something commands that fit on a real cheat sheet: name,
 * one-line syntax and summary — nothing more.
 */
@Composable
fun CheatPosterScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: CheatPosterViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        DetailTopBar(
            title = "Cheat Poster",
            onBack = { navController.popBackStack() },
        )

        if (uiState.commands.isEmpty()) {
            EmptyState(
                icon = Icons.Rounded.GridOn,
                title = "Poster unavailable",
            )
            return@Column
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Text(
                    text = "The essentials, at a glance. Pin this screen.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 4.dp),
                )
            }
            items(
                items = uiState.commands,
                key = { it.id },
            ) { command ->
                PosterRow(command = command)
            }
        }
    }
}

@Composable
private fun PosterRow(command: GitCommand) {
    GitCard(contentPadding = 14.dp) {
        Text(
            text = command.name,
            style = AppTypography.codeBody,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = command.syntax.firstOrNull().orEmpty(),
            style = AppTypography.codeSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = command.summary,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        )
    }
}
