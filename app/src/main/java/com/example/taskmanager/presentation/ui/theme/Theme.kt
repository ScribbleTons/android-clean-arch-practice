package com.example.taskmanager.presentation.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// ---- Light color scheme ----
private val LightColors = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    secondary = SecondaryCyan,
    onSecondary = Color.White,
    background = LightBackground,
    onBackground = TextDark,
    surface = LightSurface,
    onSurface = TextDark,
    error = ErrorRed
)

// ---- Dark color scheme ----
private val DarkColors = darkColorScheme(
    primary = PrimaryBlueDark,
    onPrimary = Color.White,
    secondary = SecondaryCyanDark,
    onSecondary = Color.White,
    background = DarkBackground,
    onBackground = TextLight,
    surface = DarkSurface,
    onSurface = TextLight,
    error = ErrorRed
)

// ---- Extended semantic colors ----
@Composable
fun MaterialTheme.semanticColors(): SemanticColors {
    return SemanticColors(
        success = SuccessGreen,
        warning = WarningYellow,
        info = InfoBlue
    )
}

data class SemanticColors(
    val success: Color,
    val warning: Color,
    val info: Color
)

// ---- Main theme composable ----
@Composable
fun TaskManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalView.current.context
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TaskManagerTypography,
        shapes = TaskManagerShapes,
        content = content
    )
}
