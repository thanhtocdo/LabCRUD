package com.example.labcrud.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.ColorScheme

private val DarkColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = Color.White,
    primaryContainer = PrimaryDark,
    onPrimaryContainer = Color.White,
    secondary = Accent,
    onSecondary = Color.White,
    secondaryContainer = AccentDark,
    onSecondaryContainer = Color.White,
    tertiary = Success,
    onTertiary = Color.White,
    tertiaryContainer = Success.copy(alpha = 0.8f),
    onTertiaryContainer = Color.White,
    error = Error,
    onError = Color.White,
    errorContainer = Error.copy(alpha = 0.8f),
    onErrorContainer = Color.White,
    background = Color(0xFF121212),
    onBackground = Color.White,
    surface = Color(0xFF1E1E1E),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF2D2D2D),
    onSurfaceVariant = Color(0xFFB3B3B3),
    outline = Divider,
    outlineVariant = Divider.copy(alpha = 0.5f)
)

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = Color.White,
    primaryContainer = PrimaryLight,
    onPrimaryContainer = PrimaryDark,
    secondary = Accent,
    onSecondary = Color.White,
    secondaryContainer = AccentLight,
    onSecondaryContainer = AccentDark,
    tertiary = Success,
    onTertiary = Color.White,
    tertiaryContainer = Success.copy(alpha = 0.8f),
    onTertiaryContainer = Color.White,
    error = Error,
    onError = Color.White,
    errorContainer = Error.copy(alpha = 0.8f),
    onErrorContainer = Color.White,
    background = Background,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFF0F0F0),
    onSurfaceVariant = TextSecondary,
    outline = Divider,
    outlineVariant = Divider.copy(alpha = 0.5f)
)

@Composable
fun LabCRUDTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disable dynamic color to use custom colors
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

val ColorScheme.accent: Color
    get() = Accent

val ColorScheme.onAccent: Color
    get() = Color.White

val ColorScheme.statusActiveColor: Color
    get() = StatusActiveColor

val ColorScheme.statusInactiveColor: Color
    get() = StatusInactiveColor