package com.nuvio.tv.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import com.nuvio.tv.domain.model.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusRingStyleTest {
    @Test
    fun foxFlixTvFocusOutlineKeepsConsistentReadableThickness() {
        assertEquals(2f, foxFlixTvFocusOutlineWidthDp().value, 0f)
    }

    @Test
    fun standardThemeUsesItsSolidFocusColor() {
        val style = createFocusRingStyle(ThemeColors.Ocean)

        assertEquals(Color(0xFF42A5F5), style.solidColor)
        assertTrue(style.brush() is SolidColor)
    }

    @Test
    fun allSelectableThemesUseFoxFlixOrangeFocusRing() {
        val expected = Color(0xFFFF8A3D)
        AppTheme.values().filter { it != AppTheme.CUSTOM }.forEach { theme ->
            val style = createFocusRingStyle(ThemeColors.getColorPalette(theme))
            assertEquals(expected, style.solidColor)
            assertTrue(style.brush() is SolidColor)
        }
    }

    @Test
    fun customThemeAlsoKeepsFoxFlixOrangeFocusRing() {
        val style = createFocusRingStyle(ThemeColors.getColorPalette(AppTheme.CUSTOM))
        assertEquals(Color(0xFFFF8A3D), style.solidColor)
        assertTrue(style.brush() is SolidColor)
    }
}
