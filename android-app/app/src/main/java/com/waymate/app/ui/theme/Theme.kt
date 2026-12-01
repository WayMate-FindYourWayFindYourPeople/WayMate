package com.waymate.app.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val WayMateColorScheme = lightColorScheme(
    primary = ObsidianPrimary,
    onPrimary = PureWhiteSurface,
    primaryContainer = WarmLinenContainer,
    onPrimaryContainer = ObsidianInk,
    secondary = WarmUmberSecondary,
    onSecondary = PureWhiteSurface,
    secondaryContainer = WarmStoneSurface,
    onSecondaryContainer = DarkUmberInk,
    tertiary = BronzeAccent,
    onTertiary = PureWhiteSurface,
    tertiaryContainer = WarmBeigeSurface,
    onTertiaryContainer = WarmUmberSecondary,
    background = WarmCreamBackground,
    onBackground = ObsidianInk,
    surface = PureWhiteSurface,
    onSurface = ObsidianInk,
    surfaceVariant = WarmStoneSurface,
    onSurfaceVariant = MutedStoneText,
    outline = BorderTaupe,
    outlineVariant = MutedSandSurface,
    error = ErrorCrimson,
    onError = Color.White,
    errorContainer = ErrorCrimson.copy(alpha = 0.10f),
    onErrorContainer = ErrorCrimson
)

@Composable
fun WayMateTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = true
        }
    }

    MaterialTheme(
        colorScheme = WayMateColorScheme,
        typography = Typography,
        content = content
    )
}
