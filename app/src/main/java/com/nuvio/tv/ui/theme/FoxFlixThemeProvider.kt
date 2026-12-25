package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalFoxFlixTheme = staticCompositionLocalOf { FoxFlixThemes.ModernStreaming }
val LocalFoxFlixThemeType = compositionLocalOf { FoxFlixTheme.MODERN_STREAMING }

@Composable
fun FoxFlixThemeProvider(
    theme: FoxFlixTheme = FoxFlixTheme.MODERN_STREAMING,
    content: @Composable () -> Unit
) {
    val colors = FoxFlixThemes.get(theme)
    CompositionLocalProvider(
        LocalFoxFlixTheme provides colors,
        LocalFoxFlixThemeType provides theme
    ) {
        content()
    }
}

// Convenience accessors
object FoxFlix {
    val colors: FoxFlixThemeColors
        @Composable get() = LocalFoxFlixTheme.current

    val theme: FoxFlixTheme
        @Composable get() = LocalFoxFlixThemeType.current
}
