package com.gitcheatsheet.app.features.learn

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
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.navigation.Routes
import com.gitcheatsheet.app.core.ui.components.GitCard

/**
 * Git Cheat Sheet — Learn hub.
 *
 * Launch grid for every learning feature: quiz, flashcards, interview
 * prep, tips, errors, aliases, shortcuts, cheat poster and comparisons.
 */
@Composable
fun LearnHubScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Column {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Learn",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Level up your Git, one topic at a time",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        items(
            count = learnFeatures.size,
            key = { learnFeatures[it].route },
        ) { index ->
            val feature = learnFeatures[index]
            LearnFeatureCard(
                feature = feature,
                onClick = { navController.navigate(feature.route) },
            )
        }
    }
}

private data class LearnFeature(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String,
)

private val learnFeatures = listOf(
    LearnFeature("Quiz", "30 questions, instant feedback", Icons.Rounded.Quiz, Routes.LEARN_QUIZ),
    LearnFeature("Flashcards", "Repetition that sticks", Icons.Rounded.Style, Routes.LEARN_FLASHCARDS),
    LearnFeature("Interview Prep", "25 questions with model answers", Icons.Rounded.Work, Routes.LEARN_INTERVIEW),
    LearnFeature("Tips", "40 shortcuts to mastery", Icons.Rounded.Lightbulb, Routes.LEARN_TIPS),
    LearnFeature("Common Errors", "18 error messages decoded", Icons.Rounded.ErrorOutline, Routes.LEARN_ERRORS),
    LearnFeature("Aliases", "12 ready-made shortcuts", Icons.Rounded.Book, Routes.LEARN_ALIASES),
    LearnFeature("Terminal Shortcuts", "16 faster shell tricks", Icons.Rounded.Keyboard, Routes.LEARN_SHORTCUTS),
    LearnFeature("Cheat Poster", "The essentials on one screen", Icons.Rounded.GridOn, Routes.LEARN_POSTER),
    LearnFeature("Comparisons", "Merge vs Rebase & friends", Icons.Rounded.CompareArrows, Routes.LEARN_COMPARISONS),
)

@Composable
private fun LearnFeatureCard(
    feature: LearnFeature,
    onClick: () -> Unit,
) {
    GitCard(
        onClick = onClick,
        contentPadding = 16.dp,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(13.dp),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = feature.icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(24.dp),
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = feature.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = feature.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
