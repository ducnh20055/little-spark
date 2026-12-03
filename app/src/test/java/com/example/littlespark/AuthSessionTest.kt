package com.example.littlespark

import com.example.littlespark.model.AppRoute
import com.example.littlespark.model.AppUiState
import com.example.littlespark.model.UserProfile
import org.junit.Assert.*
import org.junit.Test

class AuthSessionTest {

    @Test
    fun testInitialAppUiStateDefaults() {
        val state = AppUiState()
        assertFalse("Initial state should not be logged in", state.isLoggedIn)
        assertEquals("Initial route should be onboarding", AppRoute.ONBOARDING, state.activeRoute)
        assertEquals("Initial stars should be 0", 0, state.starsCount)
        assertEquals("Initial streak should be 0", 0, state.streakDays)
    }

    @Test
    fun testUserProfileDefaults() {
        val profile = UserProfile(uid = "test_uid", parentEmail = "test@example.com")
        assertEquals("test_uid", profile.uid)
        assertEquals("test@example.com", profile.parentEmail)
        assertEquals("Bé Minh Anh", profile.childName)
        assertEquals(35, profile.stars)
        assertEquals(120, profile.exp)
        assertEquals(5, profile.streakDays)
        assertTrue(profile.soundEnabled)
    }
}
