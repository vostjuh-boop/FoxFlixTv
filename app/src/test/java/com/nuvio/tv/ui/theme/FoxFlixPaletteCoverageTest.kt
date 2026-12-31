package com.nuvio.tv.ui.theme

import androidx.compose.ui.graphics.Color
import com.nuvio.tv.domain.model.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FoxFlixPaletteCoverageTest {
    @Test
    fun atLeastTenSelectableColorwaysAreAvailable() {
        val selectable = AppTheme.entries.filterNot { it == AppTheme.CUSTOM }
        assertTrue("FoxFlix should offer at least ten built-in colorways", selectable.size >= 10)
    }

    @Test
    fun builtInColorwaysHaveDistinctAccentColorsAndKeepFoxFlixFocusOrange() {
        val themes = AppTheme.entries.filterNot { it == AppTheme.CUSTOM }
        val palettes = themes.map { it to ThemeColors.getColorPalette(it) }
        val accents = palettes.map { it.second.secondary }.toSet()

        assertTrue("Built-in themes should provide several distinct accent colors", accents.size >= 10)
        palettes.forEach { (theme, palette) ->
            assertEquals("Focus color should remain FoxFlix orange for $theme", Color(0xFFFF8A3D), palette.focusRing)
            assertEquals("Focus gradient should remain solid FoxFlix orange for $theme", listOf(Color(0xFFFF8A3D)), palette.focusRingGradient)
        }
        assertNotEquals(palettes.first().second.secondary, palettes.last().second.secondary)
    }
}
