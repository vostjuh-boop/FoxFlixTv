package com.nuvio.tv.ui.screens.player

internal const val SUBTITLE_DELAY_MIN_MS = -180_000
internal const val SUBTITLE_DELAY_MAX_MS = 180_000
internal const val SUBTITLE_DELAY_STEP_MS = 100
internal const val SUBTITLE_DELAY_OVERLAY_TIMEOUT_MS = 20_000L

/**
 * Converts a captured video/subtitle cue difference into the supported delay range
 * before narrowing to Int, so unusually large timestamps cannot wrap around.
 */
internal fun subtitleDelayFromSyncCapture(
    capturePositionMs: Long,
    cueStartTimeMs: Long,
    reactionCompensationMs: Long = 300L,
): Int {
    val rawDelay = java.math.BigInteger.valueOf(capturePositionMs)
        .subtract(java.math.BigInteger.valueOf(cueStartTimeMs))
        .subtract(java.math.BigInteger.valueOf(reactionCompensationMs))
    return rawDelay
        .coerceIn(
            java.math.BigInteger.valueOf(SUBTITLE_DELAY_MIN_MS.toLong()),
            java.math.BigInteger.valueOf(SUBTITLE_DELAY_MAX_MS.toLong())
        )
        .toInt()
}
/** Applies a user adjustment without allowing Int overflow before clamping. */
internal fun adjustedSubtitleDelayMs(currentDelayMs: Int, deltaMs: Int): Int =
    (currentDelayMs.toLong() + deltaMs.toLong())
        .coerceIn(SUBTITLE_DELAY_MIN_MS.toLong(), SUBTITLE_DELAY_MAX_MS.toLong())
        .toInt()
/** Signed, locale-stable label used by the TV subtitle-delay controls. */
internal fun formatSubtitleDelay(delayMs: Int): String =
    String.format(java.util.Locale.US, "%+.3fs", delayMs / 1000f)
