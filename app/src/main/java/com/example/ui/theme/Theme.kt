package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = GeoBlue,
    onPrimary = Color.White,
    primaryContainer = GeoNavy,
    onPrimaryContainer = Color.White,
    secondary = GeoYellow,
    onSecondary = GeoNavy,
    secondaryContainer = GeoNavy,
    onSecondaryContainer = GeoYellow,
    background = GeoNavy,
    onBackground = Color.White,
    surface = GeoNavy,
    onSurface = Color.White,
)

private val LightColorScheme = lightColorScheme(
    primary = GeoBlue,
    onPrimary = Color.White,
    primaryContainer = GeoCard,
    onPrimaryContainer = GeoNavy,
    secondary = GeoYellow,
    onSecondary = GeoNavy,
    secondaryContainer = GeoCard,
    onSecondaryContainer = GeoNavy,
    tertiary = GeoNavy,
    onTertiary = Color.White,
    background = GeoSurface,
    onBackground = GeoNavy,
    surface = GeoSurfaceWhite,
    onSurface = GeoNavy,
    surfaceVariant = GeoCard,
    onSurfaceVariant = GeoNavyMuted,
    outline = GeoOutline,
    outlineVariant = GeoBorder,
    error = GeoRedStrong,
    onError = Color.White,
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
