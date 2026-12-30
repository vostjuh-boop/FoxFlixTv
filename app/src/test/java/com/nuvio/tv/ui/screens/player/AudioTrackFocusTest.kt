package com.nuvio.tv.ui.screens.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AudioTrackFocusTest {
    private fun track(index: Int) = TrackInfo(
        index = index,
        name = "Track $index",
        language = "en"
    )

    @Test
    fun `focus position follows remembered track after track order changes`() {
        assertEquals(1, preferredAudioTrackFocusPosition(listOf(track(9), track(7), track(2)), 7, 2))
    }

    @Test
    fun `focus position falls back to selected track when remembered track disappears`() {
        assertEquals(1, preferredAudioTrackFocusPosition(listOf(track(9), track(2)), 7, 2))
    }

    @Test
    fun `empty track list has no focus position`() {
        assertNull(preferredAudioTrackFocusPosition(emptyList(), 7, 2))
    }

    @Test
    fun `last browsed track wins when returning from adjustments`() {
        assertEquals(7, preferredAudioTrackFocusIndex(listOf(track(2), track(7), track(9)), 7, 2))
    }

    @Test
    fun `missing last browsed track falls back to selected track`() {
        assertEquals(9, preferredAudioTrackFocusIndex(listOf(track(2), track(9)), 7, 9))
    }

    @Test
    fun `missing remembered and selected tracks fall back to first available track`() {
        assertEquals(2, preferredAudioTrackFocusIndex(listOf(track(2), track(9)), 7, 5))
    }

    @Test
    fun `empty track list has no focus target`() {
        assertNull(preferredAudioTrackFocusIndex(emptyList(), 7, 2))
    }
}
