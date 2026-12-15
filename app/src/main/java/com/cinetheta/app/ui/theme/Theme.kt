package com.cinetheta.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CineThetaColorScheme = darkColorScheme(
    primary = Color(0xFFE50914),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFB20710),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFFB20710),
    onSecondary = Color.White,
    background = Color(0xFF0B0B0F),
    onBackground = Color.White,
    surface = Color(0xFF111116),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF17171D),
    onSurfaceVariant = Color(0xFFA1A1AA),
    surfaceContainer = Color(0xFF17171D),
    surfaceContainerHigh = Color(0xFF202027),
    surfaceContainerHighest = Color(0xFF202027),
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
