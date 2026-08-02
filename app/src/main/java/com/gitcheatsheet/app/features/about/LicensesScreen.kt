package com.gitcheatsheet.app.features.about

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gitcheatsheet.app.core.ui.components.DetailTopBar

/**
 * Git Cheat Sheet — Licenses screen.
 *
 * Curated open-source acknowledgements. The app is built entirely on
 * open source, so credits matter.
 */
@Composable
fun LicensesScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        DetailTopBar(title = "Licenses", onBack = { navController.popBackStack() })

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            LicenseBlock(
                name = "Kotlin",
                owner = "JetBrains",
                license = "Apache License 2.0",
            )
            LicenseBlock(
                name = "Jetpack Compose",
                owner = "Google",
                license = "Apache License 2.0",
            )
            LicenseBlock(
                name = "Material Design 3",
                owner = "Google",
                license = "Apache License 2.0",
            )
            LicenseBlock(
                name = "AndroidX (Core, Lifecycle, Navigation, DataStore)",
                owner = "Google",
                license = "Apache License 2.0",
            )
            LicenseBlock(
                name = "Kotlin Coroutines",
                owner = "JetBrains",
                license = "Apache License 2.0",
            )
            LicenseBlock(
                name = "Inter",
                owner = "Rasmus Andersson",
                license = "SIL Open Font License 1.1",
            )
            LicenseBlock(
                name = "JetBrains Mono",
                owner = "JetBrains",
                license = "SIL Open Font License 1.1",
            )
            LicenseBlock(
                name = "Git",
                owner = "Linus Torvalds & the Git community",
                license = "GPL-2.0",
                note = "Git Cheat Sheet is an independent educational app and is not affiliated with the Git project.",
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Apache License 2.0 permits use, modification and distribution, provided the license text is included. Full texts are available at the Apache Foundation and each project's repository.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun LicenseBlock(
    name: String,
    owner: String,
    license: String,
    note: String? = null,
) {
    Column(modifier = Modifier.padding(vertical = 10.dp)) {
        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "$owner \u00B7 $license",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (note != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
