package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val QuranPakColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = PureBlack,
    primaryContainer = GoldContainer,
    onPrimaryContainer = GoldLight,
    secondary = GoldLight,
    onSecondary = PureBlack,
    secondaryContainer = CardElevated,
    onSecondaryContainer = TextIvory,
    tertiary = EmeraldAccent,
    onTertiary = TextWhite,
    background = PureBlack,
    onBackground = TextWhite,
    surface = CardDarkGrey,
    onSurface = TextWhite,
    surfaceVariant = CardElevated,
    onSurfaceVariant = TextMuted,
    outline = GoldBorder,
    outlineVariant = DividerSubtle,
    error = ErrorRed,
    onError = PureBlack
)

private val QuranPakShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun QuranPakTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = QuranPakColorScheme,
        typography = QuranPakTypography,
        shapes = QuranPakShapes,
        content = content
    )
}
