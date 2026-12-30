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

/** Return the remembered option for one language without leaking focus between languages. */
internal fun rememberedSubtitleFocusOptionId(languageKey: String?, rememberedByLanguage: Map<String, String>): String? =
    languageKey?.let(rememberedByLanguage::get)

/**
 * Calculate the actual LazyColumn row index for a subtitle option. Source headings and
 * the optional sync row count as list items too, so this keeps restored focus in view.
 */
internal fun subtitleOptionListIndex(
    optionIds: List<String>,
    sourceGroupKeys: List<String>,
    targetId: String?,
    syncRowAfterId: String?
): Int? {
    if (targetId == null || optionIds.isEmpty()) return null
    var listIndex = 1 // The first row returns to the language list.
    var previousSourceKey: String? = null
    optionIds.forEachIndexed { index, optionId ->
        val sourceKey = sourceGroupKeys.getOrNull(index)
        if (sourceKey != null && sourceKey != previousSourceKey) listIndex++
        if (optionId == targetId) return listIndex
        listIndex++ // The subtitle option itself.
        if (optionId == syncRowAfterId) listIndex++
        previousSourceKey = sourceKey
    }
    return null
}

// Build 134: skip unnecessary list movement when the restored target is already visible.
// Build 135: keep asynchronous add-on updates from reclaiming active TV focus.
/** True when the target row is outside the currently visible LazyColumn range. */
internal fun subtitleListNeedsScroll(targetIndex: Int, firstVisibleIndex: Int, lastVisibleIndex: Int): Boolean =
    targetIndex < firstVisibleIndex || targetIndex > lastVisibleIndex

/** Do not reclaim TV focus after asynchronous subtitle rows arrive in the active language. */
internal fun shouldRequestSubtitleListFocus(languageKey: String?, userFocusedLanguageKey: String?): Boolean =
    languageKey != null && languageKey != userFocusedLanguageKey

/**
 * Keep already displayed subtitle rows in their original order as progressive add-on
 * results arrive. Removed rows are discarded and genuinely new rows are appended.
 */
internal fun stableSubtitleOptionIds(previousIds: List<String>, incomingIds: List<String>): List<String> {
    val incoming = incomingIds.distinct()
    val incomingSet = incoming.toSet()
    return previousIds.filter { it in incomingSet }.distinct() + incoming.filter { it !in previousIds }
}
