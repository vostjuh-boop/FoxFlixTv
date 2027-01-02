package com.nuvio.tv.ui.screens.player

import org.junit.Assert.assertEquals
import org.junit.Test

class SubtitleDelayAdjustmentBoundsTest {
    @Test
    fun `normal adjustment moves by the requested amount`() {
        assertEquals(125, adjustedSubtitleDelayMs(currentDelayMs = 25, deltaMs = 100))
        assertEquals(-75, adjustedSubtitleDelayMs(currentDelayMs = 25, deltaMs = -100))
    }

    @Test
    fun `adjustment clamps at both supported limits`() {
        assertEquals(SUBTITLE_DELAY_MAX_MS, adjustedSubtitleDelayMs(SUBTITLE_DELAY_MAX_MS, 100))
        assertEquals(SUBTITLE_DELAY_MIN_MS, adjustedSubtitleDelayMs(SUBTITLE_DELAY_MIN_MS, -100))
    }

    @Test
    fun `extreme deltas cannot overflow before clamping`() {
        assertEquals(SUBTITLE_DELAY_MAX_MS, adjustedSubtitleDelayMs(0, Int.MAX_VALUE))
        assertEquals(SUBTITLE_DELAY_MIN_MS, adjustedSubtitleDelayMs(0, Int.MIN_VALUE))
    }
}
