package com.onmind.app.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable


private val DarkColorScheme = darkColorScheme(
    primary = PurplePrimary,
    onPrimary = Color.White,

    secondary = PurpleAccent,
    onSecondary = Color.White,

    background = DarkBackground,
    onBackground = DarkTextPrimary,

    surface = DarkSurface,
    onSurface = DarkTextPrimary,

    surfaceContainer = DarkSurfaceRaised,
    surfaceContainerHigh = DarkSurfaceVariant,

    onSurfaceVariant = DarkTextSecondary,
    outline = DarkTextMuted,

    error = ErrorRed
)

private val LightColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = Color.White,

    secondary = PurpleAccent,
    onSecondary = Color.White,

    background = LightBackground,
    onBackground = LightTextPrimary,

    surface = LightSurface,
    onSurface = LightTextPrimary,

    surfaceContainer = LightSurfaceVariant,
    surfaceContainerHigh = LightSurface,

    onSurfaceVariant = LightTextSecondary,
    outline = LightTextSecondary,

    error = ErrorRed
)




@Composable
fun OnMindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = OnMindTypography,
        shapes = OnMindShapes,
        content = content
    )
}