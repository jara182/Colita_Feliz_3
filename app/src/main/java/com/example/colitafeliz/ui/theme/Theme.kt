package com.example.colitafeliz.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Emerald600,
    onPrimary = OnPrimary,
    primaryContainer = Emerald700,
    onPrimaryContainer = OnPrimary,
    secondary = Emerald600,
    onSecondary = OnPrimary,
    background = Mint50,
    onBackground = OnBackground,
    surface = Mint50,
    onSurface = OnBackground,
    surfaceVariant = Mint100,
    onSurfaceVariant = OnBackground,
    outline = Mint300
)

@Composable
fun ColitaFelizTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = LightColors, content = content)
}
