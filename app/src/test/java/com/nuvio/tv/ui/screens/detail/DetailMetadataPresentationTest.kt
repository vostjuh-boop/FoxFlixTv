package com.nuvio.tv.ui.screens.detail

import org.junit.Assert.assertEquals
import org.junit.Test

class DetailMetadataPresentationTest {
    @Test
    fun `genres discard blanks and duplicates without changing source order`() {
        assertEquals(
            listOf("Drama", "Sci-Fi", "Action"),
            visibleDetailGenres(listOf(" Drama ", "", "drama", "Sci-Fi", "Action", "Comedy"), 3)
        )
    }

    @Test
    fun `genre limit safely handles zero and negative values`() {
        assertEquals(emptyList<String>(), visibleDetailGenres(listOf("Drama"), 0))
        assertEquals(emptyList<String>(), visibleDetailGenres(listOf("Drama"), -1))
    }

    @Test
    fun `secondary metadata omits blank values and normalizes language casing`() {
        assertEquals(
            listOf("124 min", "United States", "DUTCH"),
            detailSecondaryMetadata(" 124 min ", "United States", " dutch ")
        )
    }

    @Test
    fun `secondary metadata trims all fields and keeps stable presentation order`() {
        assertEquals(
            listOf("98 min", "Belgium", "FLEMISH"),
            detailSecondaryMetadata("98 min ", " Belgium ", "Flemish")
        )
    }

    @Test
    fun `secondary metadata can be completely absent`() {
        assertEquals(emptyList<String>(), detailSecondaryMetadata(" ", null, ""))
    }
}
