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

/** Resolve a saved card by stable identity, then use a bounded positional fallback. */
internal fun resolveSavedHomeItemIndex(
    itemKeys: List<String>,
    savedItemKey: String?,
    savedIndex: Int
): Int {
    if (itemKeys.isEmpty()) return 0
    val keyedIndex = savedItemKey?.let(itemKeys::indexOf)?.takeIf { it >= 0 }
    return keyedIndex ?: savedIndex.coerceIn(0, itemKeys.lastIndex)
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
    val index = resolveSavedHomeItemIndex(
        itemKeys = row.items.list.map { it.key },
        savedItemKey = itemKey,
        // If the original row disappeared, don't transfer its card index to an unrelated rail.
        savedIndex = if (itemKey != null && row.key != saved.focusedRowKey) 0 else saved.focusedItemIndex
    )
    return row to index
}
