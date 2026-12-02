package com.example.driverdrowsinessdetection.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DriveAwareColors = darkColorScheme(
    primary = Color(0xFFD6FF4B), onPrimary = Color(0xFF25330C),
    primaryContainer = Color(0xFF333D24), onPrimaryContainer = Color(0xFFD6FF4B),
    secondary = Color(0xFFC4DF9B), onSecondary = Color(0xFF1C2116),
    secondaryContainer = Color(0xFF303820), onSecondaryContainer = Color(0xFFE9EDDE),
    tertiary = Color(0xFFEAB56B), background = Color(0xFF191C16),
    onBackground = Color(0xFFE9EDDE), surface = Color(0xFF25291F),
    onSurface = Color(0xFFE9EDDE), surfaceVariant = Color(0xFF303727),
    onSurfaceVariant = Color(0xFFABB69A), outline = Color(0xFF414B33),
    error = Color(0xFFFF896C), onError = Color(0xFF33160E)
)

@Composable
fun DriverDrowsinessDetectionTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Keep the project branding consistent across Android versions and wallpaper themes.
    MaterialTheme(colorScheme = DriveAwareColors, typography = Typography, content = content)
}
