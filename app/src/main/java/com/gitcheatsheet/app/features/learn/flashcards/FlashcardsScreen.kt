package com.gitcheatsheet.app.features.learn.flashcards

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.ui.components.BulletList
import com.gitcheatsheet.app.core.ui.components.DetailTopBar
import com.gitcheatsheet.app.core.ui.components.EmptyState
import com.gitcheatsheet.app.domain.model.GitConcept

/**
 * Git Cheat Sheet — Flashcards screen.
 *
 * Flip cards built from the concept catalog. Tap to flip; swipe the
 * buttons to move; shuffle for a fresh pass.
 */
@Composable
fun FlashcardsScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: FlashcardsViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        DetailTopBar(
            title = "Flashcards",
            onBack = { navController.popBackStack() },
            trailingActions = {
                IconButton(onClick = viewModel::shuffle) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Shuffle deck",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            },
        )

        val card = uiState.currentCard
        if (card == null || uiState.totalCards == 0) {
            EmptyState(
                icon = Icons.Rounded.Style,
                title = "No cards",
            )
            return@Column
        }

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { (uiState.currentIndex + 1).toFloat() / uiState.totalCards },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Card ${uiState.currentIndex + 1} of ${uiState.totalCards}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center,
        ) {
            Flashcard(
                card = card,
                showAnswer = uiState.showAnswer,
                onFlip = viewModel::flip,
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedButton(
                onClick = viewModel::previous,
                enabled = uiState.currentIndex > 0,
            ) {
                Icon(
                    imageVector = Icons.Rounded.ChevronLeft,
                    contentDescription = null,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Previous")
            }
            Button(
                onClick = viewModel::next,
                enabled = uiState.currentIndex < uiState.deck.lastIndex,
            ) {
                Text(if (uiState.currentIndex < uiState.deck.lastIndex) "Next" else "Last")
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                )
            }
        }
    }
}

@Composable
private fun Flashcard(
    card: GitConcept,
    showAnswer: Boolean,
    onFlip: () -> Unit,
) {
    AnimatedContent(
        targetState = showAnswer,
        transitionSpec = {
            (scaleIn(tween(200)) + fadeIn(tween(200))).togetherWith(
                scaleOut(tween(150)) + fadeOut(tween(150)),
            )
        },
        label = "flashcard",
    ) { showingAnswer ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onFlip)
                .background(
                    color = if (showingAnswer) {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    },
                    shape = RoundedCornerShape(28.dp),
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (!showingAnswer) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Question",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = card.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Tap anywhere to flip",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                ) {
                    Text(
                        text = card.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = card.definition,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    card.analogy?.let { analogy ->
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Analogy: $analogy",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                    }
                    if (card.notes.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        BulletList(items = card.notes.take(4))
                    }
                }
            }
        }
    }
}
