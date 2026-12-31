package com.nuvio.tv.ui.theme

import androidx.compose.ui.unit.sp
import org.junit.Assert.assertEquals
import org.junit.Test

class TvTypographyReadabilityTest {
    @Test
    fun compactTextStylesRemainReadableOnTelevision() {
        val typography = buildNuvioTypography(InterFamily)

        assertEquals(13.sp, typography.bodySmall.fontSize)
        assertEquals(18.sp, typography.bodySmall.lineHeight)
        assertEquals(11.sp, typography.labelSmall.fontSize)
        assertEquals(15.sp, typography.labelSmall.lineHeight)
    }

    @Test
    fun typographyTokensUseTheSelectedFontAcrossUiRoles() {
        val typography = buildNuvioTypography(DMSansFamily)
        val tokens = buildNuvioTextStyles(typography)

        assertEquals(DMSansFamily, tokens.display.fontFamily)
        assertEquals(DMSansFamily, tokens.cardTitle.fontFamily)
        assertEquals(DMSansFamily, tokens.body.fontFamily)
        assertEquals(DMSansFamily, tokens.metadata.fontFamily)
        assertEquals(DMSansFamily, tokens.button.fontFamily)
    }
}
