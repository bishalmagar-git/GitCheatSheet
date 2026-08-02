package com.gitcheatsheet.app.core.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Git Cheat Sheet — Shape system.
 *
 * Generous, comfortable rounding everywhere: cards use 24dp radii, sheets
 * and dialogs 28dp, and controls stay rounded but compact so they still
 * read as buttons, not pills.
 */
val GitShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)
