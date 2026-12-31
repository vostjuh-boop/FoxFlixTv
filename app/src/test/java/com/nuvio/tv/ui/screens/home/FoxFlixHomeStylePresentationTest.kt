package com.nuvio.tv.ui.screens.home

import com.nuvio.tv.domain.model.FoxFlixHomeStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class FoxFlixHomeStylePresentationTest {
    @Test fun eachHomeStyleHasADistinctVisualLayout() {
        val original = foxFlixHomeStylePresentation(FoxFlixHomeStyle.ORIGINAL)
        val netflix = foxFlixHomeStylePresentation(FoxFlixHomeStyle.NETFLIX)
        val glass = foxFlixHomeStylePresentation(FoxFlixHomeStyle.CINEMATIC_GLASS)

        assertNotEquals(original.portraitPosterScale, netflix.portraitPosterScale)
        assertNotEquals(netflix.landscapePosterScale, glass.landscapePosterScale)
        assertNotEquals(original.portraitWidthFactor, glass.portraitWidthFactor)
        assertNotEquals(original.heroToRowsGap, netflix.heroToRowsGap)
        assertNotEquals(netflix.heroTextWidthFraction, glass.heroTextWidthFraction)
        assertNotEquals(original.portraitRowsViewportFraction, glass.portraitRowsViewportFraction)
    }

    @Test fun netflixKeepsCompactHeroAndCinematicGlassGetsMoreBreathingRoom() {
        val netflix = foxFlixHomeStylePresentation(FoxFlixHomeStyle.NETFLIX)
        val glass = foxFlixHomeStylePresentation(FoxFlixHomeStyle.CINEMATIC_GLASS)

        assertEquals(0.46f, netflix.heroTextWidthFraction)
        assertEquals(16, netflix.heroToRowsGap.value.toInt())
        assertEquals(0.58f, glass.heroTextWidthFraction)
        assertEquals(32, glass.heroToRowsGap.value.toInt())
    }
}
