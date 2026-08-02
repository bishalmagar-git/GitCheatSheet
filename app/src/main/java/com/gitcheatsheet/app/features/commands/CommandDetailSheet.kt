package com.gitcheatsheet.app.features.commands

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gitcheatsheet.app.core.ui.components.CodeBlock
import com.gitcheatsheet.app.core.ui.components.CopyButton
import com.gitcheatsheet.app.core.ui.components.DifficultyBadge
import com.gitcheatsheet.app.core.ui.components.FavoriteButton
import com.gitcheatsheet.app.core.ui.components.IconChip
import com.gitcheatsheet.app.core.ui.theme.AppTypography
import com.gitcheatsheet.app.domain.model.GitCommand

/**
 * Git Cheat Sheet — Command detail sheet.
 *
 * A modal bottom sheet showing the full command reference: syntax,
 * example and output, with copy and favorite actions. Opened from the
 * Home screen's recent-command cards.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommandDetailSheet(
    command: GitCommand,
    isFavorite: Boolean,
    onDismiss: () -> Unit,
    onToggleFavorite: () -> Unit,
    onCopied: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = command.name,
                        style = AppTypography.codeBody.copy(fontSize = 16.sp),
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = command.summary,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                FavoriteButton(isFavorite = isFavorite, onToggle = onToggleFavorite)
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row {
                IconChip(
                    icon = Icons.Rounded.Folder,
                    label = command.category.label,
                )
                Spacer(modifier = Modifier.width(8.dp))
                DifficultyBadge(difficulty = command.difficulty)
            }

            Spacer(modifier = Modifier.height(18.dp))

            CodeBlock(
                label = "Syntax",
                code = command.syntax.joinToString("\n"),
                onCopied = onCopied,
            )

            if (command.example != null) {
                Spacer(modifier = Modifier.height(12.dp))
                CodeBlock(
                    label = "Example",
                    code = command.example,
                    onCopied = onCopied,
                )
            }

            if (command.output != null) {
                Spacer(modifier = Modifier.height(12.dp))
                CodeBlock(label = "Output", code = command.output)
            }
        }
    }
}
