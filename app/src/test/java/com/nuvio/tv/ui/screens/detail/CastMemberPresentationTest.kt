package com.nuvio.tv.ui.screens.detail

import org.junit.Assert.assertEquals
import org.junit.Test

class CastMemberPresentationTest {
    @Test fun `TMDB identity takes priority over display names`() {
        assertEquals(
            castMemberIdentityKey(42, "First Name", "Role"),
            castMemberIdentityKey(42, "Localized Name", "Different Role")
        )
    }

    @Test fun `name and character identity ignores whitespace and case`() {
        assertEquals(
            castMemberIdentityKey(null, "  Jane   Doe ", "Lead Role"),
            castMemberIdentityKey(null, "jane doe", " lead   role ")
        )
    }

    @Test fun `different characters remain separate without TMDB identity`() {
        val first = castMemberIdentityKey(null, "Jane Doe", "Pilot")
        val second = castMemberIdentityKey(null, "Jane Doe", "Captain")
        org.junit.Assert.assertNotEquals(first, second)
    }
}
