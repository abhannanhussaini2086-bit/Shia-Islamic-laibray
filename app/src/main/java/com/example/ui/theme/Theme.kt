package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.model.ThemeMode

private val LightColorScheme = lightColorScheme(
    primary = SacredEmerald,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainerLight,
    onPrimaryContainer = OnEmeraldContainerLight,
    secondary = AntiqueGold,
    onSecondary = Color.White,
    secondaryContainer = GoldContainerLight,
    onSecondaryContainer = OnGoldContainerLight,
    tertiary = TurquoiseAccent,
    onTertiary = Color.White,
    tertiaryContainer = TurquoiseContainerLight,
    background = IvoryParchment,
    onBackground = InkCharcoal,
    surface = SurfaceCardLight,
    onSurface = InkCharcoal,
    surfaceVariant = WarmAlabaster,
    onSurfaceVariant = MutedOlive,
    outline = HairlineWarm
)

private val DarkColorScheme = darkColorScheme(
    primary = WarmGold,
    onPrimary = MidnightEmeraldBg,
    primaryContainer = EmeraldContainerDark,
    onPrimaryContainer = IvoryTextDark,
    secondary = AntiqueGold,
    onSecondary = MidnightEmeraldBg,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = WarmGold,
    tertiary = TurquoiseAccent,
    onTertiary = Color.White,
    background = MidnightEmeraldBg,
    onBackground = IvoryTextDark,
    surface = MidnightSurface,
    onSurface = IvoryTextDark,
    surfaceVariant = MidnightCard,
    onSurfaceVariant = MutedSageDark,
    outline = HairlineDark
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp)
)

@Composable
fun ShiaIslamicLibraryTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
