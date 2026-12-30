package com.nuvio.tv.ui.screens.collection

import com.nuvio.tv.domain.model.Collection
import com.nuvio.tv.domain.model.CollectionFolder
import org.junit.Assert.assertEquals
import org.junit.Test

class CollectionImportMergeTest {
    @Test
    fun `matching imports replace in place and new collections append`() {
        val existing = listOf(
            Collection(id = "one", title = "Old one"),
            Collection(id = "two", title = "Keep two")
        )
        val imported = listOf(
            Collection(id = "one", title = "Updated one"),
            Collection(id = "three", title = "New three")
        )

        val result = mergeImportedCollections(existing, imported)

        assertEquals(listOf("one", "two", "three"), result.map { it.id })
        assertEquals("Updated one", result[0].title)
        assertEquals("Keep two", result[1].title)
    }

    @Test
    fun `duplicate imported collection ids resolve to the last entry`() {
        val result = mergeImportedCollections(
            existing = emptyList(),
            imported = listOf(
                Collection(id = "same", title = "First"),
                Collection(id = "same", title = "Last")
            )
        )

        assertEquals(1, result.size)
        assertEquals("Last", result.single().title)
    }

    @Test
    fun `duplicate folder ids are collapsed without losing the last folder data`() {
        val result = mergeImportedCollections(
            existing = emptyList(),
            imported = listOf(
                Collection(
                    id = "collection",
                    title = "Collection",
                    folders = listOf(
                        CollectionFolder(id = "folder", title = "Old folder"),
                        CollectionFolder(id = "folder", title = "Updated folder"),
                        CollectionFolder(id = "other", title = "Other folder")
                    )
                )
            )
        )

        val folders = result.single().folders
        assertEquals(listOf("folder", "other"), folders.map { it.id })
        assertEquals("Updated folder", folders.first().title)
    }

    @Test
    fun `empty import leaves existing collections unchanged`() {
        val existing = listOf(Collection(id = "one", title = "One"))

        assertEquals(existing, mergeImportedCollections(existing, emptyList()))
    }
}
