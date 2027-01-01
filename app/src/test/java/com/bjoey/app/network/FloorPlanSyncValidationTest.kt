package com.bjoey.app.network

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FloorPlanSyncValidationTest {

    @Test
    fun isValidSceneHtml_acceptsValidHtmlWithScript() {
        val fullDoc = "<!DOCTYPE html><html lang=\"id\"><body><script>console.log('ok')</script></body></html>"
        val minimalDoc = "<html><SCRIPT type=\"module\"></SCRIPT></html>"

        assertTrue(FloorPlanSyncManager.isValidSceneHtml(fullDoc))
        assertTrue(FloorPlanSyncManager.isValidSceneHtml(minimalDoc))
    }

    @Test
    fun isValidSceneHtml_rejectsEmptyNullOrIncompleteHtml() {
        assertFalse(FloorPlanSyncManager.isValidSceneHtml(""))
        assertFalse(FloorPlanSyncManager.isValidSceneHtml("   "))
        assertFalse(FloorPlanSyncManager.isValidSceneHtml("null"))
        assertFalse(FloorPlanSyncManager.isValidSceneHtml("<html><body>No script</body></html>"))
        assertFalse(FloorPlanSyncManager.isValidSceneHtml("<script>alert(1)</script>"))
    }
}
