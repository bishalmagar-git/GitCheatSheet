package com.gitcheatsheet.app.features.commands

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gitcheatsheet.app.core.ui.components.CodeBlock
import com.gitcheatsheet.app.core.ui.components.CopyButton
import com.gitcheatsheet.app.core.ui.components.DifficultyBadge
import com.gitcheatsheet.app.core.ui.components.FavoriteButton
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.IconChip
import com.gitcheatsheet.app.core.ui.theme.AppTypography
import com.gitcheatsheet.app.domain.model.GitCommand
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Command card.
 *
 * The centerpiece of the Commands screen: command name, summary,
 * category + difficulty chips, and expandable syntax/example/output
 * sections with copy and favorite actions.
 *
 * @param command the command to display
 * @param expanded whether the details are visible
 * @param isFavorite whether the command is favorited
 * @param onToggleExpanded toggles the details
 * @param onToggleFavorite toggles the favorite state
 * @param onCopied called when the command was copied (for history)
 */
@Composable
fun CommandCard(
    command: GitCommand,
    expanded: Boolean,
    isFavorite: Boolean,
    onToggleExpanded: () -> Unit,
    onToggleFavorite: () -> Unit,
    onCopied: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GitCard(
        onClick = onToggleExpanded,
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing),
            ),
        contentPadding = 16.dp,
    ) {
        Row(verticalAlignment = Alignment.Top) {
            // Command name + summary.
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = command.name,
                    style = AppTypography.codeBody.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = command.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Actions: favorite, copy, expand.
            Row(verticalAlignment = Alignment.CenterVertically) {
                FavoriteButton(
                    isFavorite = isFavorite,
                    onToggle = onToggleFavorite,
                )
                CopyCommandButton(
                    command = command,
                    onCopied = onCopied,
                )
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse details" else "Expand details",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(28.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconChip(
                icon = Icons.Rounded.Folder,
                label = command.category.label,
            )
            Spacer(modifier = Modifier.width(8.dp))
            DifficultyBadge(difficulty = command.difficulty)
        }

        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(animationSpec = tween(240)) + fadeIn(animationSpec = tween(240)),
            exit = shrinkVertically(animationSpec = tween(160)) + fadeOut(animationSpec = tween(160)),
        ) {
            Column(modifier = Modifier.padding(top = 14.dp)) {
                CodeBlock(
                    label = "Syntax",
                    code = command.syntax.joinToString("\n"),
                    onCopied = onCopied,
                )
                if (command.example != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    CodeBlock(
                        label = "Example",
                        code = command.example,
                        onCopied = onCopied,
                    )
                }
                if (command.output != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    CodeBlock(
                        label = "Output",
                        code = command.output,
                    )
                }
            }
        }
    }
}

/**
 * The copy action of a command card: copies the primary syntax line and
 * shows a transient "copied" state.
 */
@Composable
private fun CopyCommandButton(
    command: GitCommand,
    onCopied: () -> Unit,
) {
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    var copied by remember { mutableStateOf(false) }

    CopyButton(
        copied = copied,
        onClick = {
            clipboard.setText(AnnotatedString(command.syntax.first()))
            onCopied()
            copied = true
            scope.launch {
                delay(1200)
                copied = false
            }
        },
    )
}
