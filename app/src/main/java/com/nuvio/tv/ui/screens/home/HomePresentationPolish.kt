package com.nuvio.tv.ui.screens.home

/** A saved vertical scroll position made safe for the currently available Home rows. */
internal data class HomeInitialScrollPosition(val index: Int, val offset: Int)

internal fun homeInitialScrollPosition(
    savedIndex: Int,
    savedOffset: Int,
    rowCount: Int
): HomeInitialScrollPosition = HomeInitialScrollPosition(
    index = if (rowCount <= 0) 0 else savedIndex.coerceIn(0, rowCount - 1),
    offset = savedOffset.coerceAtLeast(0)
)

/** Small scale emphasis for hero actions when navigating with a TV remote. */
internal fun homeHeroActionFocusScale(focused: Boolean): Float =
    if (focused) 1.045f else 1f
