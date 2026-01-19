package com.vaultkit.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF86F7E8),
    onPrimary = Color(0xFF0B1F1D),
    secondary = Color(0xFFF2C572),
    onSecondary = Color(0xFF2A1B00),
    background = Color(0xFF0B0F14),
    onBackground = Color(0xFFF2F4F8),
    surface = Color(0xFF121821),
    onSurface = Color(0xFFF2F4F8)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF0E3B43),
    onPrimary = Color(0xFFE7FFFA),
    secondary = Color(0xFF7A4D00),
    onSecondary = Color(0xFFFFF4E2),
    background = Color(0xFFF7F7F4),
    onBackground = Color(0xFF1B1E25),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1B1E25)
)

@Composable
fun VaultKitTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
