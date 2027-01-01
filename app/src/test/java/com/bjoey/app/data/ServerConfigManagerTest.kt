package com.bjoey.app.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ServerConfigManagerTest {

    @Test
    fun normalizeBaseUrl_stripsFloorPlanActivePath() {
        assertEquals(
            "https://demo.trycloudflare.com",
            ServerConfigManager.normalizeBaseUrl("https://demo.trycloudflare.com/api/pos/floor-plan/active")
        )
        assertEquals(
            "https://demo.trycloudflare.com",
            ServerConfigManager.normalizeBaseUrl("https://demo.trycloudflare.com/api/pos/floor-plan/active/")
        )
    }

    @Test
    fun normalizeBaseUrl_stripsSyncShiftAndApiSuffixes() {
        assertEquals(
            "https://demo.trycloudflare.com",
            ServerConfigManager.normalizeBaseUrl("demo.trycloudflare.com/api/pos/sync-shift")
        )
        assertEquals(
            "http://192.168.1.5:3000",
            ServerConfigManager.normalizeBaseUrl("http://192.168.1.5:3000/api/")
        )
    }

    @Test
    fun normalizeBaseUrl_blankFallsBackToDefault() {
        assertEquals(
            ServerConfigManager.DEFAULT_BASE_URL,
            ServerConfigManager.normalizeBaseUrl("   ")
        )
    }
}
