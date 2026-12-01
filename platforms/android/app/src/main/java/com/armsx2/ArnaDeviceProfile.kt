package com.armsx2

import android.content.Context
import com.armsx2.config.Settings

/**
 * ArnaSX2: picks first-install settings from the device's class, so older tablets such as the
 * Galaxy Tab S6 (Snapdragon 855 / Adreno 640) and Tab S6 Lite (Exynos 9611 / Mali-G72, or
 * Snapdragon 720G / Adreno 618) start on settings they can run at full speed.
 *
 * Applied once, to a fresh install only ([com.armsx2.config.ConfigStore.seedFreshInstallDefaults]).
 * Everything stays editable in Settings afterwards.
 */
object ArnaDeviceProfile {
    enum class Tier { LOW, MID, HIGH }

    /** Adreno model number from a GL renderer string ("Adreno (TM) 640" -> 640), or null. */
    internal fun adrenoModel(renderer: String?): Int? {
        if (renderer == null || !renderer.contains("Adreno", ignoreCase = true)) return null
        return Regex("""(\d{3,4})""").find(renderer.substringAfter("Adreno", ""))?.value?.toIntOrNull()
    }

    /** Older Mali generations (Midgard T-series and Bifrost G31-G76) that struggle with PS2 GS work. */
    internal fun isOlderMali(renderer: String?): Boolean {
        if (renderer == null || !renderer.contains("Mali", ignoreCase = true)) return false
        val r = renderer.uppercase()
        if (Regex("""MALI-T\d+""").containsMatchIn(r)) return true
        val g = Regex("""MALI-G(\d+)""").find(r)?.groupValues?.get(1)?.toIntOrNull() ?: return false
        return g in 31..76
    }

    /**
     * LOW  : the OS/core-count/RAM heuristic says low-end, or an older Mali GPU (Tab S6 Lite Exynos), or Adreno < 618.
     * MID  : Adreno 618-649 (Tab S6 = Adreno 640, Tab S6 Lite 2022 = Adreno 618), Snapdragon 7xx/855/865 class.
     * HIGH : everything newer; ARMSX2 defaults are kept untouched.
     */
    internal fun tierFor(lowEndHeuristic: Boolean, renderer: String?): Tier {
        if (lowEndHeuristic || isOlderMali(renderer)) return Tier.LOW
        val adreno = adrenoModel(renderer) ?: return Tier.HIGH
        return when {
            adreno < 618 -> Tier.LOW
            adreno < 650 -> Tier.MID
            else -> Tier.HIGH
        }
    }

    fun tier(context: Context): Tier = runCatching {
        tierFor(DeviceTier.isLowEnd(context), GpuInfo.rendererName())
    }.getOrDefault(Tier.HIGH)

    /** Settings for [tier] on top of [base]. */
    internal fun applyTier(base: Settings, tier: Tier, mtvu: Boolean): Settings = when (tier) {
        Tier.LOW -> Settings.lowEndPreset(base, mtvu)
        // Mid: keep the default blending/mipmap quality but drop the costs that hurt 855-class SoCs:
        // native resolution, partial texture preloading, no ROV.
        Tier.MID -> base.copy(
            cpu = base.cpu.copy(mtvu = mtvu),
            display = base.display.copy(hwRov = false),
            output = base.output.copy(upscaleFloat = 1.0f),
            graphics = base.graphics.copy(texturePreloading = 1),
        )
        Tier.HIGH -> base
    }

    fun apply(context: Context, base: Settings): Settings = runCatching {
        applyTier(base, tier(context), DeviceTier.mtvuDefault())
    }.getOrDefault(base)
}
