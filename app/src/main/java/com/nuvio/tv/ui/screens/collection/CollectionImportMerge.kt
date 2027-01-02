package com.nuvio.tv.ui.screens.collection

import com.nuvio.tv.domain.model.Collection
import com.nuvio.tv.domain.model.CollectionFolder

data class CollectionImportSummary(
    val addedCollections: Int,
    val addedFolders: Int,
    val skippedCollections: Int,
    val skippedFolders: Int
)

internal data class CollectionImportMergeResult(
    val collections: List<Collection>,
    val summary: CollectionImportSummary
)

/**
 * Keeps locally stored collection and folder data intact. New collections and
 * folders are appended; matching collection metadata and matching folders are
 * preserved. Repeated IDs inside one import are counted and skipped.
 */
internal fun mergeImportedCollections(
    existing: List<Collection>,
    imported: List<Collection>
): CollectionImportMergeResult {
    val merged = LinkedHashMap<String, Collection>()

    existing.forEach { collection ->
        val current = merged[collection.id]
        if (current == null) {
            merged[collection.id] = collection.copy(
                folders = deduplicateExistingFolders(collection.folders)
            )
        } else {
            val folderIds = current.folders.mapTo(mutableSetOf()) { it.id }
            val additionalFolders = collection.folders.filter { folderIds.add(it.id) }
            merged[collection.id] = current.copy(folders = current.folders + additionalFolders)
        }
    }

    var addedCollections = 0
    var addedFolders = 0
    var skippedCollections = 0
    var skippedFolders = 0
    val seenImportedCollectionIds = mutableSetOf<String>()

    imported.forEach { collection ->
        if (!seenImportedCollectionIds.add(collection.id)) {
            skippedCollections++
            return@forEach
        }

        val existingCollection = merged[collection.id]
        if (existingCollection != null) {
            val folderIds = existingCollection.folders.mapTo(mutableSetOf()) { it.id }
            val newFolders = mutableListOf<CollectionFolder>()
            collection.folders.forEach { folder ->
                if (folderIds.add(folder.id)) {
                    newFolders += folder
                    addedFolders++
                } else {
                    skippedFolders++
                }
            }
            if (newFolders.isNotEmpty()) {
                merged[collection.id] = existingCollection.copy(
                    folders = existingCollection.folders + newFolders
                )
            }
        } else {
            val uniqueFolders = LinkedHashMap<String, CollectionFolder>()
            collection.folders.forEach { folder ->
                if (uniqueFolders.containsKey(folder.id)) {
                    skippedFolders++
                } else {
                    uniqueFolders[folder.id] = folder
                    addedFolders++
                }
            }
            merged[collection.id] = collection.copy(folders = uniqueFolders.values.toList())
            addedCollections++
        }
    }

    return CollectionImportMergeResult(
        collections = merged.values.toList(),
        summary = CollectionImportSummary(
            addedCollections = addedCollections,
            addedFolders = addedFolders,
            skippedCollections = skippedCollections,
            skippedFolders = skippedFolders
        )
    )
}

private fun deduplicateExistingFolders(folders: List<CollectionFolder>): List<CollectionFolder> {
    val unique = LinkedHashMap<String, CollectionFolder>()
    folders.forEach { folder -> unique[folder.id] = folder }
    return unique.values.toList()
}
