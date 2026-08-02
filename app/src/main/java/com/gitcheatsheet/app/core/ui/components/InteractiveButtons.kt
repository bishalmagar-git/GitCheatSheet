package com.gitcheatsheet.app.core.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Git Cheat Sheet — Favorite button.
 *
 * A heart toggle with a springy scale-in animation and the brand primary
 * color when active. Large touch target (48dp) for accessibility.
 */
@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String = if (isFavorite) "Remove from favorites" else "Add to favorites",
) {
    IconButton(
        onClick = onToggle,
        modifier = modifier.size(48.dp),
    ) {
        AnimatedContent(
            targetState = isFavorite,
            transitionSpec = {
                (scaleIn(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(tween(120)))
                    .togetherWith(scaleOut(spring(stiffness = Spring.StiffnessHigh)) + fadeOut(tween(90)))
            },
            label = "favorite",
        ) { favorite ->
            Icon(
                imageVector = if (favorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = contentDescription,
                tint = if (favorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

/**
 * Git Cheat Sheet — Copy button.
 *
 * Standalone copy action used on command cards: flips to a check mark
 * while "copied", with a spring pop.
 */
@Composable
fun CopyButton(
    onClick: () -> Unit,
    copied: Boolean,
    modifier: Modifier = Modifier,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier.size(48.dp),
    ) {
        AnimatedContent(
            targetState = copied,
            transitionSpec = {
                (scaleIn(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(tween(120)))
                    .togetherWith(scaleOut(spring(stiffness = Spring.StiffnessHigh)) + fadeOut(tween(90)))
            },
            label = "copied",
        ) { done ->
            Icon(
                imageVector = if (done) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                contentDescription = if (done) "Copied" else "Copy command",
                tint = if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}
