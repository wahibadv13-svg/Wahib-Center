package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = SiliconPrimaryDark,
    onPrimary = SiliconOnPrimaryDark,
    primaryContainer = SiliconPrimaryContainerDark,
    onPrimaryContainer = SiliconOnPrimaryContainerDark,
    secondary = TelemetryTealDark,
    onSecondary = OnTelemetryTealDark,
    secondaryContainer = TelemetryContainerDark,
    onSecondaryContainer = OnTelemetryContainerDark,
    tertiary = CopperTraceDark,
    onTertiary = OnCopperTraceDark,
    tertiaryContainer = CopperContainerDark,
    onTertiaryContainer = OnCopperContainerDark,
    background = SlateBackgroundDark,
    onBackground = SlateOnSurfaceDark,
    surface = SlateSurfaceDark,
    onSurface = SlateOnSurfaceDark,
    surfaceVariant = SlateSurfaceVariantDark,
    onSurfaceVariant = SlateOnSurfaceVariantDark,
    outline = SlateOutlineDark,
)

private val LightColorScheme = lightColorScheme(
    primary = SiliconPrimaryLight,
    onPrimary = SiliconOnPrimaryLight,
    primaryContainer = SiliconPrimaryContainerLight,
    onPrimaryContainer = SiliconOnPrimaryContainerLight,
    secondary = TelemetryTealLight,
    onSecondary = OnTelemetryTealLight,
    secondaryContainer = TelemetryContainerLight,
    onSecondaryContainer = OnTelemetryContainerLight,
    tertiary = CopperTraceLight,
    onTertiary = OnCopperTraceLight,
    tertiaryContainer = CopperContainerLight,
    onTertiaryContainer = OnCopperContainerLight,
    background = SlateBackgroundLight,
    onBackground = SlateOnSurfaceLight,
    surface = SlateSurfaceLight,
    onSurface = SlateOnSurfaceLight,
    surfaceVariant = SlateSurfaceVariantLight,
    onSurfaceVariant = SlateOnSurfaceVariantLight,
    outline = SlateOutlineLight,
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun WahibPortfolioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme =
        when {
            dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                val context = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }
            darkTheme -> DarkColorScheme
            else -> LightColorScheme
        }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
