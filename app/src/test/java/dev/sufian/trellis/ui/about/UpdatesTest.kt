package dev.sufian.trellis.ui.about

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UpdatesTest {

    @Test
    fun versionCodeOrdering() {
        assertEquals(100030, Updates.versionCodeOf("1.0.3-beta"))
        assertEquals(101000, Updates.versionCodeOf("1.1.0-beta"))
        assertEquals(101009, Updates.versionCodeOf("1.1.0"))
        assertEquals(102000, Updates.versionCodeOf("1.2.0-beta"))
        assertEquals(102009, Updates.versionCodeOf("1.2.0"))
        assertNull(Updates.versionCodeOf("1.2"))
        assertNull(Updates.versionCodeOf("1.100.0"))
    }

    @Test
    fun trustedApkUrlValidation() {
        val direct = Updates.releaseApkUrl("YOUR_NEW_GITHUB_USERNAME/trellis", "1.2.0-beta")
        assertEquals(
            "https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/releases/download/v1.2.0-beta/Trellis-app-release-beta.apk",
            direct
        )
        assertTrue(Updates.isTrustedApkUrl(direct))
        assertFalse(Updates.isTrustedApkUrl("https://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/releases"))
        assertFalse(Updates.isTrustedApkUrl("http://github.com/YOUR_NEW_GITHUB_USERNAME/trellis/releases/download/v1.2.0-beta/app.apk"))
        assertFalse(Updates.isTrustedApkUrl("https://evil.example/Trellis.apk"))
    }
}
