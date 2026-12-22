package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val StudioDarkColorScheme = darkColorScheme(
    primary = SunsetAmber,
    onPrimary = ObsidianBg,
    primaryContainer = SunsetAmberDark,
    onPrimaryContainer = SunsetAmberSoft,
    secondary = PacificCyan,
    onSecondary = ObsidianBg,
    secondaryContainer = PacificCyanDark,
    onSecondaryContainer = PacificCyan,
    tertiary = ViceMagenta,
    onTertiary = TextPrimary,
    tertiaryContainer = ViceMagentaDark,
    onTertiaryContainer = ViceMagenta,
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = SlateSurface,
    onSurface = TextPrimary,
    surfaceVariant = GunmetalCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = SlateSurface,
    surfaceContainer = GunmetalCard,
    surfaceContainerHigh = ElevatedControl,
    surfaceContainerHighest = HairlineBorder,
    outline = HairlineBorder,
    outlineVariant = GunmetalCard,
    error = CoralAlert,
    onError = ObsidianBg,
)

private val StudioShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp),
)

@Composable
fun TimecycleLabTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = StudioDarkColorScheme,
        typography = AppTypography,
        shapes = StudioShapes,
        content = content,
    )
}
