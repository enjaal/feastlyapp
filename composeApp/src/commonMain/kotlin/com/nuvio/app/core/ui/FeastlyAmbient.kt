package com.nuvio.app.core.ui

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

private val AmbientBlue = Color(0xFF2F6BFF)
private val AmbientRed = Color(0xFFFF4D5E)

/**
 * Paints the screen background, plus a soft blue glow (top-left) and red glow (bottom-right)
 * when the Feastly theme is active. Other themes get their plain background color.
 */
@Composable
fun Modifier.feastlyAmbientBackground(): Modifier {
    val background = MaterialTheme.colorScheme.background
    if (MaterialTheme.appTheme != AppTheme.FEASTLY) return this.background(background)
    return this
        .background(background)
        .drawBehind {
            val reach = maxOf(size.width, size.height)
            drawRect(
                brush = Brush.radialGradient(
                    colorStops = arrayOf(
                        0f to AmbientBlue.copy(alpha = 0.26f),
                        0.45f to AmbientBlue.copy(alpha = 0.09f),
                        1f to Color.Transparent,
                    ),
                    center = Offset(size.width * 0.02f, size.height * 0.0f),
                    radius = reach * 0.85f,
                ),
            )
            drawRect(
                brush = Brush.radialGradient(
                    colorStops = arrayOf(
                        0f to AmbientRed.copy(alpha = 0.22f),
                        0.45f to AmbientRed.copy(alpha = 0.08f),
                        1f to Color.Transparent,
                    ),
                    center = Offset(size.width * 0.98f, size.height * 1.0f),
                    radius = reach * 0.85f,
                ),
            )
        }
}
