package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = EmeraldDark,
    onPrimary = CreamCanvas,
    primaryContainer = EmeraldSoft,
    onPrimaryContainer = EmeraldDeep,
    secondary = GoldPrimary,
    onSecondary = InkDark,
    secondaryContainer = GoldContainer,
    onSecondaryContainer = GoldDeep,
    tertiary = TealSeal,
    onTertiary = Color.White,
    tertiaryContainer = MintSeal,
    onTertiaryContainer = EmeraldDeep,
    background = CreamPaper,
    onBackground = InkDark,
    surface = CreamCanvas,
    onSurface = InkDark,
    surfaceVariant = Color(0xFFECE6D3),
    onSurfaceVariant = InkMuted,
    outline = OutlineSage,
    outlineVariant = Color(0xFFD5CCBA),
    error = ErrorCrimson,
    onError = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    primary = GoldBright,
    onPrimary = EmeraldNight,
    primaryContainer = EmeraldContainerDark,
    onPrimaryContainer = GoldLight,
    secondary = EmeraldMid,
    onSecondary = CreamCanvas,
    secondaryContainer = Color(0xFF28200D),
    onSecondaryContainer = GoldLight,
    tertiary = MintSeal,
    onTertiary = EmeraldNight,
    background = EmeraldNight,
    onBackground = CreamCanvas,
    surface = EmeraldSurfaceDark,
    onSurface = CreamCanvas,
    surfaceVariant = Color(0xFF143C2B),
    onSurfaceVariant = Color(0xFFB7CBC0),
    outline = OutlineSageDark,
    outlineVariant = Color(0xFF1E4A36),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
)

val AppShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp),
)

@Composable
fun AbusalimTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content,
    )
}
