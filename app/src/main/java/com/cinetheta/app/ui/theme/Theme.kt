package com.cinetheta.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CineThetaColorScheme = darkColorScheme(
    primary = Color(0xFF7B2CBF),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF3A0CA3),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF4CC9F0),
    onSecondary = Color(0xFF0A0915),
    background = Color(0xFF0A0915),
    onBackground = Color.White,
    surface = Color(0xFF111116),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF171623),
    onSurfaceVariant = Color(0xFFA1A1AA),
    surfaceContainer = Color(0xFF171623),
    surfaceContainerHigh = Color(0xFF20202D),
    surfaceContainerHighest = Color(0xFF20202D),
    outline = Color(0xFF292930),
    outlineVariant = Color(0xFF292930),
    error = Color(0xFFEF4444)
)

@Suppress("UNUSED_PARAMETER")
@Composable
fun CineThetaTheme(
    appTheme: String = "CINETHETA",
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CineThetaColorScheme,
        typography = SFTypography,
        content = content
    )
}
