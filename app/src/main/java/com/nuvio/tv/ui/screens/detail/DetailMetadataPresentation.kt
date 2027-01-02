package com.nuvio.tv.ui.screens.detail

import java.util.Locale

/**
 * Normalizes incomplete or repeated metadata before it reaches the compact TV hero rows.
 * Source order is preserved so providers retain their preferred genre ordering.
 */
internal fun visibleDetailGenres(genres: List<String>, limit: Int): List<String> {
    if (limit <= 0) return emptyList()
    val seen = mutableSetOf<String>()
    return genres.asSequence()
        .map(String::trim)
        .filter(String::isNotBlank)
        .filter { seen.add(it.lowercase(Locale.ROOT)) }
        .take(limit)
        .toList()
}

internal fun detailSecondaryMetadata(
    runtime: String?,
    country: String?,
    language: String?
): List<String> = buildList {
    runtime?.trim()?.takeIf(String::isNotEmpty)?.let(::add)
    country?.trim()?.takeIf(String::isNotEmpty)?.let { add(normalizeCountryLabel(it)) }
    language?.trim()?.takeIf(String::isNotEmpty)?.let { add(it.uppercase(Locale.ROOT)) }
}
