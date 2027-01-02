package com.nuvio.tv.ui.screens.settings

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Cross-screen regression guards for the TV appearance path.
 * Detail and collection pages must share the same FoxFlix inset helper,
 * while the appearance selector must remain reachable from Settings.
 */
class FoxFlixCrossScreenTvConsistencyTest {
    private fun source(path: String) = File(path).readText()

    @Test
    fun `detail and folder pages use the shared FoxFlix horizontal inset`() {
        val detailInsets = source("src/main/java/com/nuvio/tv/ui/screens/detail/DetailContentInsets.kt")
        val detailScreen = source("src/main/java/com/nuvio/tv/ui/screens/detail/MetaDetailsScreen.kt")
        val folderScreen = source("src/main/java/com/nuvio/tv/ui/screens/collection/FolderDetailScreen.kt")

        assertTrue(detailInsets.contains("foxFlixScreenHorizontalInset()"))
        assertTrue(detailScreen.contains("detailStartInset"))
        assertTrue(folderScreen.contains("foxFlixScreenHorizontalInset()"))
    }

    @Test
    fun `appearance selector remains part of the TV settings page`() {
        val settings = source("src/main/java/com/nuvio/tv/ui/screens/settings/ThemeSettingsScreen.kt")
        val controls = source("src/main/java/com/nuvio/tv/ui/screens/settings/V2PreferenceControls.kt")

        assertTrue(settings.contains("""item(key = "foxflix_home_style") { FoxFlixHomeStyleControl() }"""))
        assertTrue(controls.contains("V2AppearancePreferenceStore.update(context)"))
        assertTrue(controls.contains("it.copy(foxFlixHomeStyle = value)"))
    }
}
