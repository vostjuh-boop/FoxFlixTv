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

/** Restore the remembered language row, falling back to the selected or first available language. */
internal fun preferredSubtitleFocusLanguageKey(
    languageKeys: List<String>,
    lastFocusedKey: String?,
    selectedKey: String?
): String? {
    if (languageKeys.isEmpty()) return null
    return lastFocusedKey?.takeIf { it in languageKeys }
        ?: selectedKey?.takeIf { it in languageKeys }
        ?: languageKeys.first()
}
