package com.nuvio.tv.ui.screens.collection

import com.nuvio.tv.domain.model.Collection
import com.nuvio.tv.domain.model.CollectionFolder

/**
 * Applies imported collections without changing the order of existing entries.
 * Imported IDs replace matching entries; new IDs are appended. Repeated IDs in
 * the import resolve to the last supplied value, while repeated folder IDs are
 * collapsed within each collection.
 */
internal fun mergeImportedCollections(
    existing: List<Collection>,
    imported: List<Collection>
): List<Collection> {
    val merged = LinkedHashMap<String, Collection>()
    existing.forEach { collection ->
        merged[collection.id] = collection.copy(
            folders = deduplicateFolders(collection.folders)
        )
    }
    imported.forEach { collection ->
        merged[collection.id] = collection.copy(
            folders = deduplicateFolders(collection.folders)
        )
    }
    return merged.values.toList()
}

private fun deduplicateFolders(folders: List<CollectionFolder>): List<CollectionFolder> {
    val unique = LinkedHashMap<String, CollectionFolder>()
    folders.forEach { folder -> unique[folder.id] = folder }
    return unique.values.toList()
}
