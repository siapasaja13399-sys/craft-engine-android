package com.craftengine.app.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CraftDarkColors = darkColorScheme(

    primary = RoyalBlue,

    onPrimary = TextPrimary,

    secondary = BlueLight,

    onSecondary = Navy900,

    background = BackgroundDark,

    onBackground = TextPrimary,

    surface = SurfaceDark,

    onSurface = TextPrimary,

    surfaceVariant = Navy700,

    onSurfaceVariant = TextSecondary,

    error = DangerRed,

    onError = TextPrimary,

    outline = BorderDark
)

@Composable
fun CraftEngineTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(

        colorScheme = CraftDarkColors,

        typography = CraftTypography,

        content = content
    )
}
