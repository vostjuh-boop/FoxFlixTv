package com.nuvio.tv.ui.screens.home

import org.junit.Assert.assertEquals
import org.junit.Test

class HomePresentationPolishTest {
    @Test fun restoredVerticalPositionIsClampedToAvailableRows() {
        assertEquals(HomeInitialScrollPosition(0, 0), homeInitialScrollPosition(-4, -12, 0))
        assertEquals(HomeInitialScrollPosition(0, 0), homeInitialScrollPosition(-4, -12, 3))
        assertEquals(HomeInitialScrollPosition(2, 48), homeInitialScrollPosition(9, 48, 3))
        assertEquals(HomeInitialScrollPosition(1, 0), homeInitialScrollPosition(1, 0, 2))
    }

    @Test fun heroActionFocusScaleIsSubtleAndReturnsToRestingSize() {
        assertEquals(1f, homeHeroActionFocusScale(false), 0f)
        assertEquals(1.045f, homeHeroActionFocusScale(true), 0f)
    }
}
