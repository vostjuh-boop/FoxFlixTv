package com.nuvio.tv.ui.screens.settings

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

/** Guards the settings-to-TV-home path so the chosen style cannot silently become a settings-only value. */
class FoxFlixHomeStyleSettingsWiringTest {
    private fun source(path: String) = File(path).readText()

    @Test
    fun `appearance page exposes the FoxFlix home style selector`() {
        val settings = source("src/main/java/com/nuvio/tv/ui/screens/settings/ThemeSettingsScreen.kt")
        assertTrue(settings.contains("""item(key = "foxflix_home_style") { FoxFlixHomeStyleControl() }"""))
    }

    @Test
    fun `selector observes and saves the device preference`() {
        val controls = source("src/main/java/com/nuvio/tv/ui/screens/settings/V2PreferenceControls.kt")
        assertTrue(controls.contains("V2AppearancePreferenceStore.flow(context)"))
        assertTrue(controls.contains("collectAsState(initial = null)"))
        assertTrue(controls.contains("V2AppearancePreferenceStore.update(context)"))
        assertTrue(controls.contains("it.copy(foxFlixHomeStyle = value)"))
    }

    @Test
    fun `saved selection is provided to and consumed by the home screen`() {
        val activity = source("src/main/java/com/nuvio/tv/MainActivity.kt")
        val home = source("src/main/java/com/nuvio/tv/ui/screens/home/ModernHomeContent.kt")
        assertTrue(activity.contains("V2AppearancePreferenceStore.flow(applicationContext)"))
        assertTrue(activity.contains("LocalFoxFlixHomeStyle provides appearance.foxFlixHomeStyle"))
        assertTrue(home.contains("LocalFoxFlixHomeStyle.current"))
    }
}
