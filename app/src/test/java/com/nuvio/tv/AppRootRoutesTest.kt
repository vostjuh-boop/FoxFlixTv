package com.nuvio.tv

import com.nuvio.tv.ui.navigation.Screen
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppRootRoutesTest {
    @Test
    fun collectionsIsImmediatelyAfterHomeInThePrimaryNavigation() {
        val routes = appRootRoutes(
            discoverInSidebar = false,
            calendarInMenu = false,
            scoutInMenu = false
        ).toList()

        assertEquals(Screen.Home.route, routes[0])
        assertEquals(Screen.Collections.route, routes[1])
    }

    @Test
    fun optionalDestinationsDoNotDisplaceHomeAndCollections() {
        val routes = appRootRoutes(
            discoverInSidebar = true,
            calendarInMenu = true,
            scoutInMenu = true
        ).toList()

        assertEquals(Screen.Home.route, routes[0])
        assertEquals(Screen.Collections.route, routes[1])
        assertTrue(Screen.Discover.route in routes)
        assertTrue(Screen.Calendar.route in routes)
        assertTrue(Screen.Scout.route in routes)
    }

    @Test
    fun hiddenDestinationsAreNotAddedToRootNavigation() {
        val routes = appRootRoutes(
            discoverInSidebar = false,
            calendarInMenu = false,
            scoutInMenu = false
        )

        assertFalse(Screen.Discover.route in routes)
        assertFalse(Screen.Calendar.route in routes)
        assertFalse(Screen.Scout.route in routes)
    }
}
