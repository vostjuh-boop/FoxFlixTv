package com.nuvio.tv.ui.components

import org.junit.Assert.assertEquals
import org.junit.Test

class SidebarNavigationPresentationTest {
    @Test
    fun focusScaleIsSubtleAndReturnsToRestingSize() {
        assertEquals(1f, sidebarFocusScaleTarget(false), 0f)
        assertEquals(1.025f, sidebarFocusScaleTarget(true), 0f)
    }

    @Test
    fun focusOutlineIsVisibleOnlyForTheActiveDpadTarget() {
        assertEquals(0f, sidebarFocusBorderWidthDp(false), 0f)
        assertEquals(2.5f, sidebarFocusBorderWidthDp(true), 0f)
    }
}
