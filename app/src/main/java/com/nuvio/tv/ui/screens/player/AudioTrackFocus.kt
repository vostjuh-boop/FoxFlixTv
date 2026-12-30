package com.nuvio.tv.ui.screens.player

/**
 * Prefer returning focus to the row the viewer was browsing before opening audio adjustments.
 * If that row disappeared after a track refresh, fall back to the active track, then the first row.
 */
internal fun preferredAudioTrackFocusIndex(
    tracks: List<TrackInfo>,
    lastFocusedIndex: Int?,
    selectedIndex: Int
): Int? {
    if (tracks.isEmpty()) return null
    return lastFocusedIndex?.takeIf { candidate -> tracks.any { it.index == candidate } }
        ?: selectedIndex.takeIf { candidate -> tracks.any { it.index == candidate } }
        ?: tracks.first().index
}

/** Resolve the remembered track identity to its current LazyColumn position after track refreshes. */
internal fun preferredAudioTrackFocusPosition(
    tracks: List<TrackInfo>,
    lastFocusedIndex: Int?,
    selectedIndex: Int
): Int? {
    val targetTrackIndex = preferredAudioTrackFocusIndex(tracks, lastFocusedIndex, selectedIndex) ?: return null
    return tracks.indexOfFirst { it.index == targetTrackIndex }.takeIf { it >= 0 }
}
