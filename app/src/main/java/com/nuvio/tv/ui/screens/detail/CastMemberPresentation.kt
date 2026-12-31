package com.nuvio.tv.ui.screens.detail

import java.util.Locale

/** Stable identity for cast rows when providers return duplicate or whitespace-varied entries. */
internal fun castMemberIdentityKey(tmdbId: Int?, name: String, character: String?): String {
    if (tmdbId != null) return "tmdb:$tmdbId"
    fun normalize(value: String?): String = value.orEmpty()
        .trim()
        .replace(Regex("\\s+"), " ")
        .lowercase(Locale.ROOT)
    return "name:${normalize(name)}|character:${normalize(character)}"
}
