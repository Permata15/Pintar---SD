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
    primary = SkyPrimary,
    onPrimary = Color.White,
    primaryContainer = SkyPrimaryContainer,
    onPrimaryContainer = OnSkyPrimaryContainer,
    secondary = SunnyAmber,
    onSecondary = Color.White,
    secondaryContainer = SunnyAmberContainer,
    onSecondaryContainer = OnSunnyAmberContainer,
    tertiary = BerryPink,
    onTertiary = Color.White,
    tertiaryContainer = BerryPinkContainer,
    onTertiaryContainer = OnBerryPinkContainer,
    background = StorybookCream,
    onBackground = InkDark,
    surface = StorybookSurface,
    onSurface = InkDark,
    surfaceVariant = StorybookSurfaceVariant,
    onSurfaceVariant = InkMuted,
    error = WrongCoral,
    onError = Color.White,
    errorContainer = WrongCoralContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = SkyPrimaryDark,
    onPrimary = Color(0xFF0A192F),
    primaryContainer = SkyPrimaryContainerDark,
    onPrimaryContainer = Color(0xFFDBEAFE),
    secondary = SunnyAmberDark,
    onSecondary = Color(0xFF1F1300),
    secondaryContainer = SunnyAmberContainerDark,
    onSecondaryContainer = Color(0xFFFEF3C7),
    tertiary = BerryPinkDark,
    onTertiary = Color(0xFF2B0718),
    tertiaryContainer = BerryPinkContainerDark,
    onTertiaryContainer = Color(0xFFFCE7F3),
    background = DarkBg,
    onBackground = Color(0xFFF9FAFB),
    surface = DarkSurface,
    onSurface = Color(0xFFF9FAFB),
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFD1D5DB),
    error = Color(0xFFFB7185),
    onError = Color(0xFF2A0711),
    errorContainer = Color(0xFF7F1D1D)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun PintarSdTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
