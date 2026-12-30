package com.nuvio.tv

import com.nuvio.tv.ui.navigation.Screen
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppRootRoutesTest {

    @Test
    fun `collections is always available as a root navigation destination`() {
        val routes = appRootRoutes(
            discoverInSidebar = false,
            calendarInMenu = false,
            scoutInMenu = false
        )

        assertTrue(routes.contains(Screen.Home.route))
        assertTrue(routes.contains(Screen.Collections.route))
    }

    @Test
    fun `optional root destinations follow their menu visibility settings`() {
        val hiddenRoutes = appRootRoutes(
            discoverInSidebar = false,
            calendarInMenu = false,
            scoutInMenu = false
        )
        val visibleRoutes = appRootRoutes(
            discoverInSidebar = true,
            calendarInMenu = true,
            scoutInMenu = true
        )

        assertFalse(hiddenRoutes.contains(Screen.Discover.route))
        assertFalse(hiddenRoutes.contains(Screen.Calendar.route))
        assertFalse(hiddenRoutes.contains(Screen.Scout.route))
        assertTrue(visibleRoutes.contains(Screen.Discover.route))
        assertTrue(visibleRoutes.contains(Screen.Calendar.route))
        assertTrue(visibleRoutes.contains(Screen.Scout.route))
    }
}
