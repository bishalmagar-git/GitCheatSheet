package com.gitcheatsheet.app.features.learn.interview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Work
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
import com.gitcheatsheet.app.core.ui.components.DetailTopBar
import com.gitcheatsheet.app.core.ui.components.DifficultyBadge
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.IconChip
import com.gitcheatsheet.app.domain.model.InterviewQuestion

/**
 * Git Cheat Sheet — Interview prep screen.
 *
 * Real interview questions with expandable model answers, tagged by
 * topic and difficulty.
 */
@Composable
fun InterviewScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: InterviewViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        DetailTopBar(
            title = "Interview Prep",
            onBack = { navController.popBackStack() },
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(
                    text = "25 questions, answered the way interviewers expect",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp),
                )
            }
            items(
                items = uiState.questions,
                key = { it.id },
            ) { question ->
                InterviewCard(
                    question = question,
                    expanded = question.id in uiState.expandedIds,
                    onToggle = { viewModel.toggleExpanded(question.id) },
                )
            }
        }
    }
}

@Composable
private fun InterviewCard(
    question: InterviewQuestion,
    expanded: Boolean,
    onToggle: () -> Unit,
) {
    GitCard(
        onClick = onToggle,
        containerColor = if (expanded) {
            MaterialTheme.colorScheme.surfaceContainerHigh
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconChip(icon = Icons.Rounded.Work, label = question.topic)
            Spacer(modifier = Modifier.width(8.dp))
            DifficultyBadge(difficulty = question.difficulty)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        if (expanded) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = question.answer,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = if (expanded) "Tap to collapse" else "Tap for the model answer",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}
