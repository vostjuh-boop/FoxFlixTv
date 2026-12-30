package com.nuvio.tv.ui.screens.player

import org.junit.Assert.assertEquals
import org.junit.Test

class SubtitleDelayDisplayTest {
    @Test
    fun `positive delay is explicitly signed in seconds`() {
        assertEquals("+0.250s", formatSubtitleDelay(250))
    }

    @Test
    fun `negative delay is explicitly signed in seconds`() {
        assertEquals("-1.500s", formatSubtitleDelay(-1500))
    }

    @Test
    fun `zero delay is shown with a neutral signed value`() {
        assertEquals("+0.000s", formatSubtitleDelay(0))
    }

    @Test
    fun `supported endpoints are represented consistently`() {
        assertEquals("-180.000s", formatSubtitleDelay(SUBTITLE_DELAY_MIN_MS))
        assertEquals("+180.000s", formatSubtitleDelay(SUBTITLE_DELAY_MAX_MS))
    }
}
