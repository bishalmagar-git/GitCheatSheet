package com.gitcheatsheet.app.core.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Git Cheat Sheet — Git logo.
 *
 * A crisp, vector-drawn Git mark: rounded hexagon with the signature
 * stem and three circles. Used on the Home hero, splash and About screen.
 *
 * @param color stroke/fill color of the mark
 * @param size diameter of the logo
 * @param description accessibility label
 */
@Composable
fun GitLogo(
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    description: String = "Git logo",
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = description },
    ) {
        val w = this.size.width
        val h = this.size.height

        // The mark is defined on a 42x24 unit grid centered in the canvas.
        fun x(u: Float) = w / 2f + (u - 21f) / 42f * w
        fun y(u: Float) = h / 2f + (u - 12f) / 24f * h

        val strokeWidth = w * 0.16f

        // Rounded hexagon outline: flat top/bottom, points left/right.
        val hexagon = Path().apply {
            moveTo(x(10.5f), y(0f))
            lineTo(x(31.5f), y(0f))
            lineTo(x(42f), y(12f))
            lineTo(x(31.5f), y(24f))
            lineTo(x(10.5f), y(24f))
            lineTo(x(0f), y(12f))
            close()
        }
        drawPath(
            path = hexagon,
            color = color,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            ),
        )

        // Vertical stem from the top edge down into the bottom circle.
        drawLine(
            color = color,
            start = Offset(x(21f), y(2.5f)),
            end = Offset(x(21f), y(17f)),
            strokeWidth = strokeWidth * 0.85f,
            cap = StrokeCap.Round,
        )

        // Three circles: two flanking the stem, one at the bottom.
        val circleRadius = w * 0.13f
        drawCircle(color = color, radius = circleRadius, center = Offset(x(10f), y(9f)))
        drawCircle(color = color, radius = circleRadius, center = Offset(x(32f), y(9f)))
        drawCircle(color = color, radius = circleRadius, center = Offset(x(21f), y(19f)))
    }
}
