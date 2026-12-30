package com.nuvio.tv.ui.screens.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SubtitleTrackFocusTest {
    @Test
    fun `option list index includes source headings before the focused option`() {
        assertEquals(
            4,
            subtitleOptionListIndex(
                optionIds = listOf("embedded-a", "addon-a", "addon-b"),
                sourceGroupKeys = listOf("embedded", "addon", "addon"),
                targetId = "addon-a",
                syncRowAfterId = null
            )
        )
    }

    @Test
    fun `option list index includes sync row before later options`() {
        assertEquals(
            5,
            subtitleOptionListIndex(
                optionIds = listOf("embedded-a", "addon-a"),
                sourceGroupKeys = listOf("embedded", "addon"),
                targetId = "addon-a",
                syncRowAfterId = "embedded-a"
            )
        )
    }

    @Test
    fun `option list index is null when target is unavailable`() {
        assertNull(
            subtitleOptionListIndex(
                optionIds = listOf("embedded-a"),
                sourceGroupKeys = listOf("embedded"),
                targetId = "missing",
                syncRowAfterId = null
            )
        )
    }

    @Test
    fun `option list index accounts for repeated and changing source groups with sync row`() {
        assertEquals(
            8,
            subtitleOptionListIndex(
                optionIds = listOf("embedded-a", "embedded-b", "addon-a", "addon-b"),
                sourceGroupKeys = listOf("embedded", "embedded", "addon-one", "addon-two"),
                targetId = "addon-b",
                syncRowAfterId = "embedded-a"
            )
        )
    }

    @Test
    fun `progressive subtitle results preserve existing order and append new rows`() {
        assertEquals(
            listOf("embedded-a", "addon-b", "addon-c"),
            stableSubtitleOptionIds(
                previousIds = listOf("embedded-a", "addon-b"),
                incomingIds = listOf("addon-c", "embedded-a", "addon-b")
            )
        )
    }

    @Test
    fun `progressive subtitle order removes unavailable rows and deduplicates results`() {
        assertEquals(
            listOf("addon-b", "addon-c"),
            stableSubtitleOptionIds(
                previousIds = listOf("embedded-a", "addon-b"),
                incomingIds = listOf("addon-b", "addon-c", "addon-c")
            )
        )
    }

    @Test
    fun `visible focused row does not trigger an extra scroll`() {
        assertEquals(false, subtitleListNeedsScroll(5, 3, 7))
    }

    @Test
    fun `focused row above visible range requires scroll`() {
        assertEquals(true, subtitleListNeedsScroll(2, 3, 7))
    }

    @Test
    fun `focused row below visible range requires scroll`() {
        assertEquals(true, subtitleListNeedsScroll(8, 3, 7))
    }

    @Test
    fun `subtitle list focus is restored for a new language`() {
        assertEquals(true, shouldRequestSubtitleListFocus("nl", null))
        assertEquals(true, shouldRequestSubtitleListFocus("en", "nl"))
    }

    @Test
    fun `subtitle list focus is not reclaimed after user navigation in same language`() {
        assertEquals(false, shouldRequestSubtitleListFocus("nl", "nl"))
        assertEquals(false, shouldRequestSubtitleListFocus(null, "nl"))
    }

    @Test
    fun `subtitle metadata removes blanks and duplicate labels`() {
        assertEquals("Exact match · WEB", subtitleRowSecondLine(" Exact match ", "WEB"))
        assertEquals("WEB", subtitleRowSecondLine("WEB", " WEB "))
        assertNull(subtitleRowSecondLine(" ", null))
    }

    @Test
    fun `last browsed subtitle is restored when still available`() {
        assertEquals("sub-b", preferredSubtitleFocusOptionId(listOf("sub-a", "sub-b"), "sub-b", "sub-a"))
    }

    @Test
    fun `active subtitle is used when last browsed option disappeared`() {
        assertEquals("sub-c", preferredSubtitleFocusOptionId(listOf("sub-a", "sub-c"), "sub-b", "sub-c"))
    }

    @Test
    fun `first available subtitle is used when remembered and active options disappeared`() {
        assertEquals("sub-a", preferredSubtitleFocusOptionId(listOf("sub-a", "sub-c"), "sub-b", "sub-d"))
    }

    @Test
    fun `empty options have no focus target`() {
        assertNull(preferredSubtitleFocusOptionId(emptyList(), "sub-b", "sub-a"))
    }

    @Test
    fun `remembered language is restored when still available`() {
        assertEquals("nl", preferredSubtitleFocusLanguageKey(listOf("en", "nl"), "nl", "en"))
    }

    @Test
    fun `remembered subtitle option is scoped to its language`() {
        val remembered = mapOf("nl" to "nl-sub-b", "en" to "en-sub-a")
        assertEquals("nl-sub-b", rememberedSubtitleFocusOptionId("nl", remembered))
        assertEquals("en-sub-a", rememberedSubtitleFocusOptionId("en", remembered))
        assertNull(rememberedSubtitleFocusOptionId("fr", remembered))
        assertNull(rememberedSubtitleFocusOptionId(null, remembered))
    }

    @Test
    fun `selected language is used when remembered language disappeared`() {
        assertEquals("en", preferredSubtitleFocusLanguageKey(listOf("en", "fr"), "nl", "en"))
    }

    @Test
    fun `first language is used when remembered and selected languages disappeared`() {
        assertEquals("en", preferredSubtitleFocusLanguageKey(listOf("en", "fr"), "nl", "de"))
    }

    @Test
    fun `empty language list has no focus target`() {
        assertNull(preferredSubtitleFocusLanguageKey(emptyList(), "nl", "en"))
    }

    @Test
    fun `embedded subtitle uses localized built in label`() {
        assertEquals("Ingebouwd", subtitleSourceLabel(true, "OpenSubtitles", "Ingebouwd"))
    }

    @Test
    fun `addon subtitle includes its source name`() {
        assertEquals("Add-on · OpenSubtitles", subtitleSourceLabel(false, "OpenSubtitles", "Ingebouwd"))
    }

    @Test
    fun `unnamed addon subtitle uses generic source label`() {
        assertEquals("Add-on", subtitleSourceLabel(false, "  ", "Ingebouwd"))
    }

    @Test
    fun `generic plugin name uses generic source label`() {
        assertEquals("Add-on", subtitleSourceLabel(false, "Plugin", "Ingebouwd"))
    }

    @Test
    fun `embedded source is grouped separately from addons`() {
        assertEquals("embedded", subtitleSourceGroupKey("INTERNAL", "Ingebouwd", "Ingebouwd"))
        assertEquals("embedded", subtitleSourceGroupKey("ADDON", "Ingebouwd", "Ingebouwd"))
    }

    @Test
    fun `addon source grouping retains addon identity`() {
        assertEquals("Add-on · OpenSubtitles", subtitleSourceGroupKey("ADDON", "Add-on · OpenSubtitles", "Ingebouwd"))
    }

    @Test
    fun `source heading appears at the start of a source group`() {
        assertEquals(true, subtitleSourceHeaderVisible(null, "embedded"))
        assertEquals(true, subtitleSourceHeaderVisible("embedded", "Add-on · OpenSubtitles"))
    }

    @Test
    fun `source heading marks the group containing the active subtitle`() {
        assertEquals("Ingebouwd · ACTIEF", subtitleSourceHeaderLabel("Ingebouwd", true))
    }

    @Test
    fun `source heading leaves inactive groups unmarked`() {
        assertEquals("Add-on · OpenSubtitles", subtitleSourceHeaderLabel("Add-on · OpenSubtitles", false))
    }

    @Test
    fun `source heading is not repeated within the same group`() {
        assertEquals(false, subtitleSourceHeaderVisible("Add-on · OpenSubtitles", "Add-on · OpenSubtitles"))
    }
}
