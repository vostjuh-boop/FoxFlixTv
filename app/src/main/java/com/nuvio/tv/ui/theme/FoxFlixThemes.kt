package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

// ============================================
// FOXFLIX PREMIUM THEMES
// ============================================

enum class FoxFlixTheme {
    LIQUID_GLASS,
    CINEMATIC_HOME,
    MODERN_STREAMING
}

data class FoxFlixThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val primary: Color,
    val accent: Color,
    val gold: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val glassBackground: Color = Color.Transparent,
    val glassBorder: Color = Color.Transparent
)

object FoxFlixThemes {

    val LiquidGlass = FoxFlixThemeColors(
        background = Color(0xFF03050A),
        surface = Color(0xFF0A0E17).copy(alpha = 0.65f),
        surfaceElevated = Color(0xFF121826).copy(alpha = 0.75f),
        primary = Color(0xFFE85D04),
        accent = Color(0xFFF48C06),
        gold = Color(0xFFFFBA08),
        textPrimary = Color(0xFFF8F9FA),
        textSecondary = Color(0xFFADB5BD),
        glassBackground = Color(0xFF0A0E17).copy(alpha = 0.45f),
        glassBorder = Color(0xFFE85D04).copy(alpha = 0.35f)
    )

    val CinematicHome = FoxFlixThemeColors(
        background = Color(0xFF000000),
        surface = Color(0xFF0A0A0A),
        surfaceElevated = Color(0xFF141414),
        primary = Color(0xFFE85D04),
        accent = Color(0xFFFF6B35),
        gold = Color(0xFFFFD700),
        textPrimary = Color(0xFFFFFFFF),
        textSecondary = Color(0xFFB0B0B0),
        glassBackground = Color(0xFF000000).copy(alpha = 0.6f),
        glassBorder = Color.White.copy(alpha = 0.08f)
    )

    val ModernStreaming = FoxFlixThemeColors(
        background = Color(0xFF0D0D0D),
        surface = Color(0xFF1A1A1A),
        surfaceElevated = Color(0xFF242424),
        primary = Color(0xFFE85D04),
        accent = Color(0xFFF48C06),
        gold = Color(0xFFFFBA08),
        textPrimary = Color(0xFFF5F5F5),
        textSecondary = Color(0xFFA0A0A0),
        glassBackground = Color(0xFF1A1A1A).copy(alpha = 0.8f),
        glassBorder = Color(0xFFE85D04).copy(alpha = 0.25f)
    )

    fun get(theme: FoxFlixTheme): FoxFlixThemeColors = when (theme) {
        FoxFlixTheme.LIQUID_GLASS -> LiquidGlass
        FoxFlixTheme.CINEMATIC_HOME -> CinematicHome
        FoxFlixTheme.MODERN_STREAMING -> ModernStreaming
    }
}

// Helper brushes
fun FoxFlixThemeColors.heroGradient(): Brush = Brush.verticalGradient(
    colors = listOf(Color.Transparent, background.copy(alpha = 0.85f), background)
)

fun FoxFlixThemeColors.glassBrush(): Brush = Brush.linearGradient(
    colors = listOf(
        glassBackground.copy(alpha = 0.9f),
        glassBackground.copy(alpha = 0.5f)
    )
)
