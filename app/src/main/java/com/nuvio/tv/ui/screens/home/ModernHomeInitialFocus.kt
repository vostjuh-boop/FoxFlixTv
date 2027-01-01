package com.nuvio.tv.ui.screens.home

import kotlin.math.abs

/**
 * Resolve the saved row by stable identity first. If that row no longer exists, use the
 * nearest surviving global row position instead of unexpectedly jumping to the first rail.
 */
internal fun resolveSavedHomeRow(
    rows: List<HeroCarouselRow>,
    saved: HomeScreenFocusState
): HeroCarouselRow? {
    if (rows.isEmpty()) return null
    saved.focusedRowKey?.let { key ->
        rows.firstOrNull { it.key == key }?.let { return it }
    }
    if (saved.focusedRowKey == null && saved.focusedRowIndex == -1) {
        rows.firstOrNull { it.key == MODERN_CONTINUE_WATCHING_ROW_KEY }?.let { return it }
    }
    return rows.withIndex()
        .minWithOrNull(
            compareBy<IndexedValue<HeroCarouselRow>> {
                abs(it.value.globalRowIndex - saved.focusedRowIndex)
            }.thenBy { it.index }
        )?.value
}

/** Resolve before composing the hero and rows, including the first frame after Back. */
internal fun resolveModernHomeInitialFocus(
    rows: List<HeroCarouselRow>,
    saved: HomeScreenFocusState
): Pair<HeroCarouselRow, Int>? {
    if (rows.isEmpty()) return null
    if (!saved.hasSavedFocus) return rows.first() to 0
    val row = resolveSavedHomeRow(rows, saved) ?: return null
    val itemKey = saved.focusedItemKeyByRow[row.key]
    val keyedIndex = itemKey?.let { key -> row.items.list.indexOfFirst { it.key == key } }
    val savedIndex = saved.focusedItemIndex.coerceIn(0, (row.items.size - 1).coerceAtLeast(0))
    val index = when {
        keyedIndex == null -> savedIndex
        keyedIndex >= 0 -> keyedIndex
        // The focused title left its row while Home was away: the one that moved into its place takes focus.
        row.key == saved.focusedRowKey -> savedIndex
        else -> 0
    }
    return row to index
}
