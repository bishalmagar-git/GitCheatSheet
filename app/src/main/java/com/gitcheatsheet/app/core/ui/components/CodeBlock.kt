package com.gitcheatsheet.app.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.gitcheatsheet.app.core.ui.theme.AppTypography
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Git Cheat Sheet — Code block.
 *
 * A terminal-style block that renders command syntax in JetBrains Mono
 * with a "copy" action and a brief "copied" confirmation. Used for
 * syntax, examples and outputs across the app.
 *
 * @param code the text to display
 * @param label optional header line (e.g. "Syntax", "Example", "Output")
 * @param onCopied optional callback when the user copies (used for copy history)
 * @param monoLine whether the block is a single line (more compact)
 */
@Composable
fun CodeBlock(
    code: String,
    modifier: Modifier = Modifier,
    label: String? = null,
    onCopied: (() -> Unit)? = null,
    monoLine: Boolean = false,
) {
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    var copied by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            if (label != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    CopyAffordance(
                        onClick = {
                            clipboard.setText(AnnotatedString(code))
                            if (onCopied != null) onCopied()
                            copied = true
                            scope.launch {
                                delay(1200)
                                copied = false
                            }
                        },
                        copied = copied,
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
            }
            Text(
                text = code,
                style = AppTypography.codeBody,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = if (monoLine) 1 else Int.MAX_VALUE,
                overflow = if (monoLine) TextOverflow.Ellipsis else TextOverflow.Clip,
            )
        }
    }
}

/** Compact copy icon that flips to a check mark while "copied". */
@Composable
private fun CopyAffordance(
    onClick: () -> Unit,
    copied: Boolean,
) {
    val tint = if (copied) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant

    androidx.compose.material3.IconButton(
        onClick = onClick,
        modifier = Modifier.size(40.dp),
    ) {
        androidx.compose.animation.AnimatedContent(
            targetState = copied,
            label = "copyState",
        ) { isCopied ->
            Icon(
                imageVector = if (isCopied) Icons.Rounded.Done else Icons.Rounded.ContentCopy,
                contentDescription = if (isCopied) "Copied" else "Copy",
                tint = tint,
            )
        }
    }
}

/**
 * Git Cheat Sheet — Empty state.
 *
 * A friendly, centered illustration-free empty state with an icon, title
 * and optional subtitle.
 */
@Composable
fun EmptyState(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    shape = RoundedCornerShape(28.dp),
                )
                .padding(24.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        if (subtitle != null) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            )
        }
    }
}
