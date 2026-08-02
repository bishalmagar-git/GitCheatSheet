package com.gitcheatsheet.app.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.gitcheatsheet.app.domain.model.Difficulty

/**
 * Git Cheat Sheet — Difficulty badge.
 *
 * A small rounded pill showing the learning effort of a command or
 * question, tinted from green (beginner) to red (advanced).
 */
@Composable
fun DifficultyBadge(
    difficulty: Difficulty,
    modifier: Modifier = Modifier,
) {
    val (label, color) = when (difficulty) {
        Difficulty.BEGINNER -> difficulty.label to Color(0xFF5BB98C)
        Difficulty.INTERMEDIATE -> difficulty.label to MaterialTheme.colorScheme.tertiary
        Difficulty.ADVANCED -> difficulty.label to MaterialTheme.colorScheme.error
    }

    Box(
        modifier = modifier.background(
            color = color.copy(alpha = 0.14f),
            shape = RoundedCornerShape(10.dp),
        ),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
        )
    }
}

/**
 * Git Cheat Sheet — Icon chip.
 *
 * Small rounded chip with a leading icon + label, used for category
 * badges and metadata rows.
 */
@Composable
fun IconChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.background(
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = RoundedCornerShape(10.dp),
        ).padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
    ) {
        androidx.compose.material3.Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(end = 6.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
