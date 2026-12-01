package com.armsx2

import com.armsx2.ArnaDeviceProfile.Tier
import com.armsx2.config.Settings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** ArnaSX2: device classes for first-install tuning (Galaxy Tab S6 family and others). */
class ArnaDeviceProfileTest {
    @Test
    fun tabS6AdrenoIsMid() {
        assertEquals(Tier.MID, ArnaDeviceProfile.tierFor(false, "Adreno (TM) 640"))
    }

    @Test
    fun tabS6Lite2022AdrenoIsMid() {
        assertEquals(Tier.MID, ArnaDeviceProfile.tierFor(false, "Adreno (TM) 618"))
    }

    @Test
    fun tabS6LiteMaliIsLow() {
        assertEquals(Tier.LOW, ArnaDeviceProfile.tierFor(false, "Mali-G72"))
        assertTrue(ArnaDeviceProfile.isOlderMali("Mali-T830"))
        assertFalse(ArnaDeviceProfile.isOlderMali("Mali-G715"))
    }

    @Test
    fun newerAdrenoIsHigh() {
        assertEquals(Tier.HIGH, ArnaDeviceProfile.tierFor(false, "Adreno (TM) 740"))
        assertEquals(Tier.HIGH, ArnaDeviceProfile.tierFor(false, null))
    }

    @Test
    fun lowEndHeuristicWins() {
        assertEquals(Tier.LOW, ArnaDeviceProfile.tierFor(true, "Adreno (TM) 740"))
        assertEquals(Tier.LOW, ArnaDeviceProfile.tierFor(false, "Adreno (TM) 610"))
    }

    @Test
    fun midKeepsBlendingButUsesNativeResolution() {
        val base = Settings()
        val mid = ArnaDeviceProfile.applyTier(base, Tier.MID, mtvu = true)
        assertEquals(1.0f, mid.output.upscaleFloat)
        assertEquals(1, mid.graphics.texturePreloading)
        assertEquals(base.graphics.accurateBlendingUnit, mid.graphics.accurateBlendingUnit)
        assertEquals(base, ArnaDeviceProfile.applyTier(base, Tier.HIGH, mtvu = true))
    }

    @Test
    fun fpsPatchesOnByDefaultAndRoundTrip() {
        val s = Settings()
        assertTrue(s.emuCore.enable60FpsPatches)
        val off = s.copy(emuCore = s.emuCore.copy(enable60FpsPatches = false))
        assertFalse(Settings.fromJson(off.toJson()).emuCore.enable60FpsPatches)
    }
}
