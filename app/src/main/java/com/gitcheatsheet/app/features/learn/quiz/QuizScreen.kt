package com.gitcheatsheet.app.features.learn.quiz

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
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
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
import com.gitcheatsheet.app.core.ui.components.DetailTopBar
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.domain.model.QuizQuestion

/**
 * Git Cheat Sheet — Quiz screen.
 *
 * One question at a time with instant right/wrong feedback, an
 * explanation, a progress bar and a final score screen.
 */
@Composable
fun QuizScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: QuizViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        DetailTopBar(
            title = "Quiz",
            onBack = { navController.popBackStack() },
        )

        if (uiState.finished) {
            QuizResult(
                uiState = uiState,
                onRestart = viewModel::restart,
                onBack = { navController.popBackStack() },
            )
            return@Column
        }

        val question = uiState.currentQuestion ?: return@Column

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { (uiState.currentIndex + 1).toFloat() / uiState.totalQuestions },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Question ${uiState.currentIndex + 1} of ${uiState.totalQuestions}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = question.question,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(20.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(
                count = question.options.size,
                key = { it },
            ) { index ->
                val selected = uiState.selectedAnswer == index
                val isCorrect = index == question.answerIndex
                val answered = uiState.selectedAnswer != null

                OptionCard(
                    option = question.options[index],
                    state = when {
                        answered && isCorrect -> OptionState.CORRECT
                        answered && selected -> OptionState.WRONG
                        else -> OptionState.IDLE
                    },
                    onClick = { viewModel.selectAnswer(index) },
                )
            }

            if (uiState.selectedAnswer != null) {
                item {
                    GitCard(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh) {
                        Text(
                            text = if (uiState.selectedAnswer == question.answerIndex) {
                                "Correct!"
                            } else {
                                "Not quite — the answer is: ${question.options[question.answerIndex]}"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = if (uiState.selectedAnswer == question.answerIndex) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.error
                            },
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = viewModel::next,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = if (uiState.currentIndex == uiState.questions.lastIndex) {
                                    "See results"
                                } else {
                                    "Next question"
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

private enum class OptionState { IDLE, CORRECT, WRONG }

@Composable
private fun OptionCard(
    option: String,
    state: OptionState,
    onClick: () -> Unit,
) {
    val container = when (state) {
        OptionState.IDLE -> MaterialTheme.colorScheme.surfaceContainer
        OptionState.CORRECT -> MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
        OptionState.WRONG -> MaterialTheme.colorScheme.error.copy(alpha = 0.12f)
    }

    GitCard(
        onClick = if (state == OptionState.IDLE) onClick else null,
        containerColor = container,
        contentPadding = 16.dp,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = option,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
            )
            when (state) {
                OptionState.CORRECT -> Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = "Correct answer",
                    tint = MaterialTheme.colorScheme.primary,
                )
                OptionState.WRONG -> Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Wrong answer",
                    tint = MaterialTheme.colorScheme.error,
                )
                OptionState.IDLE -> {}
            }
        }
    }
}

@Composable
private fun QuizResult(
    uiState: QuizUiState,
    onRestart: () -> Unit,
    onBack: () -> Unit,
) {
    val score = if (uiState.totalQuestions == 0) 0 else uiState.correctCount * 100 / uiState.totalQuestions
    val message = when {
        score >= 90 -> "Master level. Impressive!"
        score >= 70 -> "Great work — nearly there."
        score >= 50 -> "Solid start — keep practicing."
        else -> "Keep going — review the basics and retry."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier
                .size(88.dp)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(28.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.Terminal,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(44.dp),
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "$score%",
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${uiState.correctCount} of ${uiState.totalQuestions} correct",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(28.dp))
        Button(
            onClick = onRestart,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = null,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Try again")
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Back to Learn")
        }
    }
}
