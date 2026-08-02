package com.gitcheatsheet.app.features.settings

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gitcheatsheet.app.BuildConfig
import com.gitcheatsheet.app.core.navigation.Routes
import com.gitcheatsheet.app.core.ui.components.GitCard
import com.gitcheatsheet.app.core.ui.components.SectionHeader
import com.gitcheatsheet.app.core.ui.theme.FontScale
import com.gitcheatsheet.app.core.ui.theme.ThemeMode

/**
 * Git Cheat Sheet — Settings screen.
 *
 * Appearance (theme mode, dynamic color, font size) and data hygiene
 * (clear history) plus links to About and Licenses.
 */
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModelFactory: androidx.lifecycle.ViewModelProvider.Factory,
) {
    val viewModel: SettingsViewModel = viewModel(factory = viewModelFactory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var confirmClearDialog by remember { mutableStateOf<ClearTarget?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(modifier = Modifier.height(20.dp))

        SectionHeader(title = "Appearance", subtitle = "How Git Cheat Sheet looks")
        Spacer(modifier = Modifier.height(12.dp))

        GitCard(contentPadding = 20.dp) {
            SettingLabel(icon = Icons.Rounded.Palette, title = "Theme")
            Spacer(modifier = Modifier.height(12.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                ThemeMode.entries.forEachIndexed { index, mode ->
                    SegmentedButton(
                        selected = uiState.themeMode == mode,
                        onClick = { viewModel.setThemeMode(mode) },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = ThemeMode.entries.size),
                    ) {
                        Text(mode.label, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Dynamic color",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Use your wallpaper's palette (Android 12+)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = uiState.dynamicColorEnabled,
                    onCheckedChange = { viewModel.setDynamicColorEnabled(it) },
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        GitCard(contentPadding = 20.dp) {
            SettingLabel(icon = Icons.Rounded.FormatSize, title = "Font size")
            Spacer(modifier = Modifier.height(12.dp))
            FontScale.entries.forEach { scale ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(
                        selected = uiState.fontScale == scale,
                        onClick = { viewModel.setFontScale(scale) },
                    )
                    Text(
                        text = scale.label,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(start = 4.dp),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader(title = "Data", subtitle = "Everything stays on this device")
        Spacer(modifier = Modifier.height(12.dp))

        GitCard(contentPadding = 8.dp) {
            ClearRow(
                title = "Clear recent searches",
                description = "Remove your saved search terms",
                onClear = { confirmClearDialog = ClearTarget.SEARCHES },
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            ClearRow(
                title = "Clear recent commands",
                description = "Remove the recently viewed list",
                onClear = { confirmClearDialog = ClearTarget.RECENTS },
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            ClearRow(
                title = "Clear copy history",
                description = "Remove the copied commands list",
                onClear = { confirmClearDialog = ClearTarget.COPIES },
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader(title = "About")
        Spacer(modifier = Modifier.height(12.dp))

        GitCard(contentPadding = 8.dp) {
            LinkRow(
                icon = Icons.Rounded.Info,
                title = "About Git Cheat Sheet",
                subtitle = "Version ${BuildConfig.VERSION_NAME}",
                onClick = { navController.navigate(Routes.ABOUT) },
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            LinkRow(
                icon = Icons.Rounded.AutoAwesome,
                title = "Open source licenses",
                subtitle = "Libraries this app is built with",
                onClick = { navController.navigate(Routes.LICENSES) },
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            LinkRow(
                icon = Icons.Rounded.Android,
                title = "Rate Git Cheat Sheet",
                subtitle = "Your review helps other developers",
                onClick = {
                    try {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse(PLAY_STORE_URL)),
                        )
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(context, "Play Store not available", Toast.LENGTH_SHORT).show()
                    }
                },
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Git Cheat Sheet v${BuildConfig.VERSION_NAME} — 100% offline · no ads · no tracking",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(24.dp))
    }

    confirmClearDialog?.let { target ->
        AlertDialog(
            onDismissRequest = { confirmClearDialog = null },
            title = { Text("Clear ${target.label}?") },
            text = { Text("This removes the ${target.label.lowercase()} from this device. It cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    when (target) {
                        ClearTarget.SEARCHES -> viewModel.clearSearchHistory()
                        ClearTarget.RECENTS -> viewModel.clearRecentCommands()
                        ClearTarget.COPIES -> viewModel.clearCopyHistory()
                    }
                    confirmClearDialog = null
                }) {
                    Text("Clear", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearDialog = null }) { Text("Cancel") }
            },
        )
    }
}

/** Play Store listing URL — only used when the user explicitly taps "Rate". */
private const val PLAY_STORE_URL =
    "https://play.google.com/store/apps/details?id=com.gitcheatsheet.app"

private enum class ClearTarget(val label: String) {
    SEARCHES("recent searches"),
    RECENTS("recent commands"),
    COPIES("copy history"),
}

@Composable
private fun SettingLabel(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        androidx.compose.material3.Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(start = 10.dp),
        )
    }
}

@Composable
private fun ClearRow(
    title: String,
    description: String,
    onClear: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        TextButton(onClick = onClear) {
            Text("Clear", color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
private fun LinkRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String?,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        androidx.compose.material3.Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 14.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        androidx.compose.material3.Icon(
            imageVector = Icons.Rounded.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
