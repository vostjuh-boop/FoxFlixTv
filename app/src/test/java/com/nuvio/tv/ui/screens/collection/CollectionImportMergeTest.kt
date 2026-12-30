package com.nuvio.tv.ui.screens.collection

import com.nuvio.tv.domain.model.Collection
import com.nuvio.tv.domain.model.CollectionFolder
import org.junit.Assert.assertEquals
import org.junit.Test

class CollectionImportMergeTest {
    @Test
    fun `matching collection keeps local settings and adds only new folders`() {
        val existing = listOf(
            Collection(
                id = "one",
                title = "Local title",
                pinToTop = true,
                folders = listOf(CollectionFolder(id = "kept", title = "Local folder"))
            )
        )
        val imported = listOf(
            Collection(
                id = "one",
                title = "Imported title",
                pinToTop = false,
                folders = listOf(
                    CollectionFolder(id = "kept", title = "Imported replacement"),
                    CollectionFolder(id = "new", title = "New folder")
                )
            ),
            Collection(id = "two", title = "New collection")
        )

        val result = mergeImportedCollections(existing, imported)

        assertEquals(listOf("one", "two"), result.collections.map { it.id })
        assertEquals("Local title", result.collections.first().title)
        assertEquals(true, result.collections.first().pinToTop)
        assertEquals(
            listOf("kept", "new"),
            result.collections.first().folders.map { it.id }
        )
        assertEquals("Local folder", result.collections.first().folders.first().title)
        assertEquals(
            CollectionImportSummary(
                addedCollections = 1,
                addedFolders = 1,
                skippedCollections = 0,
                skippedFolders = 1
            ),
            result.summary
        )
    }

    @Test
    fun `repeated imported collection ids are skipped after the first occurrence`() {
        val result = mergeImportedCollections(
            existing = emptyList(),
            imported = listOf(
                Collection(
                    id = "same",
                    title = "First",
                    folders = listOf(CollectionFolder(id = "first-folder", title = "First folder"))
                ),
                Collection(
                    id = "same",
                    title = "Duplicate",
                    folders = listOf(CollectionFolder(id = "second-folder", title = "Second folder"))
                )
            )
        )

        assertEquals(1, result.collections.size)
        assertEquals("First", result.collections.single().title)
        assertEquals(listOf("first-folder"), result.collections.single().folders.map { it.id })
        assertEquals(CollectionImportSummary(1, 1, 1, 0), result.summary)
    }

    @Test
    fun `duplicate folder ids in matching collections are skipped and counted`() {
        val existing = listOf(
            Collection(
                id = "collection",
                title = "Collection",
                folders = listOf(CollectionFolder(id = "already", title = "Local folder"))
            )
        )
        val imported = listOf(
            Collection(
                id = "collection",
                title = "Imported title",
                folders = listOf(
                    CollectionFolder(id = "already", title = "Replacement"),
                    CollectionFolder(id = "new", title = "New folder"),
                    CollectionFolder(id = "new", title = "Duplicate new folder")
                )
            )
        )

        val result = mergeImportedCollections(existing, imported)

        assertEquals(listOf("already", "new"), result.collections.single().folders.map { it.id })
        assertEquals("Local folder", result.collections.single().folders.first().title)
        assertEquals(CollectionImportSummary(0, 1, 0, 2), result.summary)
    }

    @Test
    fun `mixed import reports added and skipped entries accurately`() {
        val existing = listOf(
            Collection(
                id = "existing",
                title = "Existing",
                folders = listOf(CollectionFolder(id = "same", title = "Existing folder"))
            )
        )
        val imported = listOf(
            Collection(
                id = "existing",
                title = "Imported existing",
                folders = listOf(
                    CollectionFolder(id = "same", title = "Duplicate folder"),
                    CollectionFolder(id = "added", title = "Added folder")
                )
            ),
            Collection(
                id = "new",
                title = "New collection",
                folders = listOf(
                    CollectionFolder(id = "new-folder", title = "New folder"),
                    CollectionFolder(id = "new-folder", title = "Duplicate new folder")
                )
            ),
            Collection(
                id = "new",
                title = "Duplicate collection",
                folders = listOf(CollectionFolder(id = "ignored", title = "Ignored folder"))
            ),
            Collection(id = "empty", title = "Empty collection")
        )

        val result = mergeImportedCollections(existing, imported)

        assertEquals(listOf("existing", "new", "empty"), result.collections.map { it.id })
        assertEquals(
            CollectionImportSummary(
                addedCollections = 2,
                addedFolders = 2,
                skippedCollections = 1,
                skippedFolders = 2
            ),
            result.summary
        )
    }

    @Test
    fun `empty import leaves existing collections unchanged`() {
        val existing = listOf(Collection(id = "one", title = "One"))

        val result = mergeImportedCollections(existing, emptyList())

        assertEquals(existing, result.collections)
        assertEquals(CollectionImportSummary(0, 0, 0, 0), result.summary)
    }
}
