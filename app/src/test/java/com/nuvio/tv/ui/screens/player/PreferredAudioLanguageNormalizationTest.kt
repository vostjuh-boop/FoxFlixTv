package com.nuvio.tv.ui.screens.player

import com.nuvio.tv.data.local.AudioLanguageOption
import org.junit.Assert.assertEquals
import org.junit.Test

class PreferredAudioLanguageNormalizationTest {

    @Test
    fun `device ISO 639-3 language codes normalize to player language tags`() {
        assertEquals(
            listOf("nl", "en"),
            resolvePreferredAudioLanguages(
                preferredAudioLanguage = AudioLanguageOption.DEVICE,
                secondaryPreferredAudioLanguage = null,
                deviceLanguages = listOf("nld", "eng")
            )
        )
    }

    @Test
    fun `secondary preferred audio language is normalized too`() {
        assertEquals(
            listOf("en", "nl"),
            resolvePreferredAudioLanguages(
                preferredAudioLanguage = "eng",
                secondaryPreferredAudioLanguage = "dut",
                deviceLanguages = emptyList()
            )
        )
    }

    @Test
    fun `original audio language keeps its regional tag`() {
        assertEquals(
            listOf("nl-be"),
            resolvePreferredAudioLanguages(
                preferredAudioLanguage = AudioLanguageOption.ORIGINAL,
                secondaryPreferredAudioLanguage = null,
                deviceLanguages = emptyList(),
                contentOriginalLanguage = "nl-BE"
            )
        )
    }
}
