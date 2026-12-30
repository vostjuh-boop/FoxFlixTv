package com.nuvio.tv.ui.screens.collection

import com.nuvio.tv.domain.model.AddonCatalogCollectionSource
import com.nuvio.tv.domain.model.CollectionSource
import com.nuvio.tv.domain.model.TmdbCollectionMediaType
import com.nuvio.tv.domain.model.TmdbCollectionSource
import com.nuvio.tv.domain.model.TraktCollectionSource

internal enum class CollectionFolderMediaKind {
    MOVIES,
    SERIES,
    MIXED,
    UNKNOWN
}

internal fun collectionFolderMediaKind(sources: List<CollectionSource>): CollectionFolderMediaKind {
    val kinds = sources.mapNotNull { source ->
        when (source) {
            is AddonCatalogCollectionSource -> when (source.type.trim().lowercase()) {
                "movie", "movies" -> CollectionFolderMediaKind.MOVIES
                "series", "tv", "show" -> CollectionFolderMediaKind.SERIES
                else -> null
            }
            is TmdbCollectionSource -> when (source.mediaType) {
                TmdbCollectionMediaType.MOVIE -> CollectionFolderMediaKind.MOVIES
                TmdbCollectionMediaType.TV -> CollectionFolderMediaKind.SERIES
            }
            is TraktCollectionSource -> when (source.mediaType) {
                TmdbCollectionMediaType.MOVIE -> CollectionFolderMediaKind.MOVIES
                TmdbCollectionMediaType.TV -> CollectionFolderMediaKind.SERIES
            }
        }
    }.toSet()

    return when {
        kinds.isEmpty() -> CollectionFolderMediaKind.UNKNOWN
        kinds.size > 1 -> CollectionFolderMediaKind.MIXED
        else -> kinds.first()
    }
}
