package com.nuvio.tv.ui.screens.collection

import com.nuvio.tv.domain.model.AddonCatalogCollectionSource
import com.nuvio.tv.domain.model.TmdbCollectionMediaType
import com.nuvio.tv.domain.model.TmdbCollectionSource
import com.nuvio.tv.domain.model.TmdbCollectionSourceType
import com.nuvio.tv.domain.model.TraktCollectionSource
import org.junit.Assert.assertEquals
import org.junit.Test

class CollectionFolderMediaKindTest {
    @Test
    fun `addon movie and series types are classified consistently`() {
        assertEquals(
            CollectionFolderMediaKind.MOVIES,
            collectionFolderMediaKind(listOf(AddonCatalogCollectionSource("a", "movie", "movies")))
        )
        assertEquals(
            CollectionFolderMediaKind.SERIES,
            collectionFolderMediaKind(listOf(AddonCatalogCollectionSource("a", "series", "shows")))
        )
    }

    @Test
    fun `TMDB and Trakt media types are classified`() {
        assertEquals(
            CollectionFolderMediaKind.MOVIES,
            collectionFolderMediaKind(listOf(TmdbCollectionSource(TmdbCollectionSourceType.DISCOVER, "Films")))
        )
        assertEquals(
            CollectionFolderMediaKind.SERIES,
            collectionFolderMediaKind(listOf(TraktCollectionSource("Shows", 1L, TmdbCollectionMediaType.TV)))
        )
    }

    @Test
    fun `mixed and unknown source types are not mislabeled`() {
        assertEquals(
            CollectionFolderMediaKind.MIXED,
            collectionFolderMediaKind(
                listOf(
                    AddonCatalogCollectionSource("a", "movie", "movies"),
                    AddonCatalogCollectionSource("a", "series", "shows")
                )
            )
        )
        assertEquals(CollectionFolderMediaKind.UNKNOWN, collectionFolderMediaKind(emptyList()))
        assertEquals(
            CollectionFolderMediaKind.UNKNOWN,
            collectionFolderMediaKind(listOf(AddonCatalogCollectionSource("a", "other", "other")))
        )
    }
}
