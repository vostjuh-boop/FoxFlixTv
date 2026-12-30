package com.nuvio.tv.ui.screens.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SubtitleTrackFocusTest {
    @Test
    fun `last browsed subtitle is restored when still available`() {
        assertEquals("sub-b", preferredSubtitleFocusOptionId(listOf("sub-a", "sub-b"), "sub-b", "sub-a"))
    }

    @Test
    fun `active subtitle is used when last browsed option disappeared`() {
        assertEquals("sub-c", preferredSubtitleFocusOptionId(listOf("sub-a", "sub-c"), "sub-b", "sub-c"))
    }

    @Test
    fun `first available subtitle is used when remembered and active options disappeared`() {
        assertEquals("sub-a", preferredSubtitleFocusOptionId(listOf("sub-a", "sub-c"), "sub-b", "sub-d"))
    }

    @Test
    fun `empty options have no focus target`() {
        assertNull(preferredSubtitleFocusOptionId(emptyList(), "sub-b", "sub-a"))
    }
}
