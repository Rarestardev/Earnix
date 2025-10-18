package com.rarestardev.earnix.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EarnixColorScheme = lightColorScheme(
    background = backgroundColor,
    surface = backgroundColor,
    onPrimary = itemColor,
    onBackground = textColor,
    onSurface = iconColor,
    onSecondary = secondaryColor
)

@Composable
fun EarnixTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = EarnixColorScheme,
        typography = Typography,
        content = content,
        shapes = EarnixShapes
    )
}