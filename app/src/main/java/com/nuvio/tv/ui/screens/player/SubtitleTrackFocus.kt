package com.nuvio.tv.ui.screens.player

/**
 * Keep the last browsed subtitle option as the focus target while it remains available.
 * Otherwise use the active option, then the first option in the current language.
 */
internal fun preferredSubtitleFocusOptionId(
    optionIds: List<String>,
    lastFocusedId: String?,
    selectedId: String?
): String? {
    if (optionIds.isEmpty()) return null
    return lastFocusedId?.takeIf { it in optionIds }
        ?: selectedId?.takeIf { it in optionIds }
        ?: optionIds.first()
}
