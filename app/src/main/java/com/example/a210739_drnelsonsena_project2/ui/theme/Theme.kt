package com.example.a210739_drnelsonsena_project2.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ================= LIGHT COLOR SCHEME =================
private val LightColors = lightColorScheme(
    primary = BluePrimary,
    secondary = BlueSecondary,
    tertiary = AccentGreen,
    background = LightBackground,
    surface = CardWhite,
    surfaceVariant = LightAccent,
    error = ErrorRedMain,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black,
    onError = Color.White,
    errorContainer = ErrorRed,
    onErrorContainer = ErrorRedDark
)

// ================= DARK COLOR SCHEME =================
private val DarkColors = darkColorScheme(
    primary = DarkPrimary,
    secondary = DarkSecondary,
    tertiary = AccentGreen,
    background = Color(0xFF0F172A),// dark navy (lebih cantik)
    surface = Color(0xFF1E293B) ,    // slate blue surface
    surfaceVariant = Color(0xFF2C2C2C),
    error = ErrorRedMain,
    onPrimary = DarkText,
    onSecondary = DarkBackground,
    onTertiary = Color.White,
    onBackground = DarkText,
    onSurface = DarkText,
    onError = DarkText,
    errorContainer = ErrorRed,
    onErrorContainer = ErrorRedDark

)

// ================= BRAIN BRIDGE THEME =================
@Composable
fun BrainBridgeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = BrainBridgeTypography,
        shapes = BrainBridgeShapes,
        content = content
    )
}