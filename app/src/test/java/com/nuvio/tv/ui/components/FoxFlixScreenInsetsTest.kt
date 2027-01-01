package com.nuvio.tv.ui.components

import org.junit.Assert.assertEquals
import org.junit.Test

class FoxFlixScreenInsetsTest {
    @Test
    fun v2DetailAndCollectionPagesShareTheCinematicInset() {
        assertEquals(24f, foxFlixScreenHorizontalInsetDp(isV2 = true, originalInsetDp = 48f).value, 0f)
    }

    @Test
    fun originalExperienceKeepsItsThemeProvidedInset() {
        assertEquals(48f, foxFlixScreenHorizontalInsetDp(isV2 = false, originalInsetDp = 48f).value, 0f)
    }

    @Test
    fun originalInsetCanFollowTheActiveThemeSpacing() {
        assertEquals(56f, foxFlixScreenHorizontalInsetDp(isV2 = false, originalInsetDp = 56f).value, 0f)
    }
}
