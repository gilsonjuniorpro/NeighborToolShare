package com.neighbortoolshare.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = WorkshopTealDark,
    secondary = ToolStoneDark,
    tertiary = ToolStoneDark,
    background = BenchSurfaceDark,
    surface = BenchSurfaceDark,
)

private val LightColorScheme = lightColorScheme(
    primary = WorkshopTeal,
    secondary = ToolStone,
    tertiary = ToolStone,
    background = BenchSurface,
    surface = BenchSurface,
    onBackground = Ink,
    onSurface = Ink,
)

@Composable
fun NeighborToolShareTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
