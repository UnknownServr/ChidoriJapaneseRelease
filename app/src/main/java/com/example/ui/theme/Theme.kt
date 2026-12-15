package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ChidoriExtendedColors(
    val cardGray: Color,
    val lockedSurface: Color,
    val pinkContainer: Color,
    val coralOption: Color,
    val successGreen: Color,
    val mutedText: Color,
    val isDark: Boolean
)

val LocalChidoriColors = staticCompositionLocalOf {
    ChidoriExtendedColors(
        cardGray = ChidoriSurfaceGray,
        lockedSurface = ChidoriLockedGray,
        pinkContainer = ChidoriPinkContainer,
        coralOption = ChidoriCoral,
        successGreen = ChidoriSuccessGreen,
        mutedText = ChidoriTextMuted,
        isDark = false
    )
}

private val LightColorScheme = lightColorScheme(
    primary = ChidoriCrimson,
    onPrimary = ChidoriWhite,
    primaryContainer = ChidoriPinkContainer,
    onPrimaryContainer = ChidoriCrimsonDark,
    secondary = ChidoriCoral,
    onSecondary = ChidoriWhite,
    secondaryContainer = ChidoriSurfaceGray,
    onSecondaryContainer = ChidoriTextPrimary,
    background = ChidoriWhite,
    onBackground = ChidoriTextPrimary,
    surface = ChidoriWhite,
    onSurface = ChidoriTextPrimary,
    surfaceVariant = ChidoriSurfaceGray,
    onSurfaceVariant = ChidoriTextMuted,
    outline = ChidoriCrimson
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFE03A3A),
    onPrimary = ChidoriWhite,
    primaryContainer = Color(0xFF6B1717),
    onPrimaryContainer = Color(0xFFFFDADA),
    secondary = Color(0xFFE65B5B),
    onSecondary = ChidoriWhite,
    secondaryContainer = ChidoriDarkSurfaceVariant,
    onSecondaryContainer = ChidoriDarkTextPrimary,
    background = ChidoriDarkBackground,
    onBackground = ChidoriDarkTextPrimary,
    surface = ChidoriDarkSurface,
    onSurface = ChidoriDarkTextPrimary,
    surfaceVariant = ChidoriDarkSurfaceVariant,
    onSurfaceVariant = ChidoriDarkTextMuted,
    outline = Color(0xFFE03A3A)
)

@Composable
fun ChidoriTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) {
        ChidoriExtendedColors(
            cardGray = ChidoriDarkSurfaceVariant,
            lockedSurface = ChidoriDarkLocked,
            pinkContainer = Color(0xFF4D1E1E),
            coralOption = Color(0xFFD94A4A),
            successGreen = Color(0xFF22C55E),
            mutedText = ChidoriDarkTextMuted,
            isDark = true
        )
    } else {
        ChidoriExtendedColors(
            cardGray = ChidoriSurfaceGray,
            lockedSurface = ChidoriLockedGray,
            pinkContainer = ChidoriPinkContainer,
            coralOption = ChidoriCoral,
            successGreen = ChidoriSuccessGreen,
            mutedText = ChidoriTextMuted,
            isDark = false
        )
    }

    CompositionLocalProvider(LocalChidoriColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ChidoriTypography,
            content = content
        )
    }
}
