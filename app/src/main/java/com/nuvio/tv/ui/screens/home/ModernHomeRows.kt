package com.nuvio.tv.ui.screens.home

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nuvio.tv.domain.model.FoxFlixHomeStyle

/** Shared TV layout tokens keep the three selectable FoxFlix home styles visually distinct. */
/** TV-safe focus-ring thickness keeps selection clear without crowding adjacent cards. */
internal fun foxFlixCardFocusBorderWidthDp(style: FoxFlixHomeStyle): Float = when (style) {
    FoxFlixHomeStyle.ORIGINAL -> 2f
    FoxFlixHomeStyle.NETFLIX -> 2.25f
    FoxFlixHomeStyle.CINEMATIC_GLASS -> 2.5f
}

/** Caption spacing follows each style's visual density and remains stable during DPAD navigation. */
internal fun foxFlixPosterCaptionGapDp(style: FoxFlixHomeStyle): Float = when (style) {
    FoxFlixHomeStyle.ORIGINAL -> 8f
    FoxFlixHomeStyle.NETFLIX -> 6f
    FoxFlixHomeStyle.CINEMATIC_GLASS -> 10f
}

internal fun foxFlixFocusGlideDurationMillis(style: FoxFlixHomeStyle): Int = when (style) {
    FoxFlixHomeStyle.ORIGINAL -> 180
    FoxFlixHomeStyle.NETFLIX -> 150
    FoxFlixHomeStyle.CINEMATIC_GLASS -> 220
}

internal data class FoxFlixHomeStylePresentation(
    val portraitPosterScale: Float,
    val landscapePosterScale: Float,
    val portraitWidthFactor: Float,
    val landscapeWidthFactor: Float,
    val portraitHeightFactor: Float,
    val continueWatchingScale: Float,
    val continueWatchingWideWidthFactor: Float,
    val portraitRowsViewportFraction: Float,
    val landscapeRowsViewportFraction: Float,
    val heroToRowsGap: androidx.compose.ui.unit.Dp,
    val heroTextWidthFraction: Float,
    val layoutTransitionDurationMillis: Int,
    val heroContentFadeDurationMillis: Int,
    val backdropStartTint: Color,
    val backdropEndTint: Color,
    val backdropTintAlpha: Float,
    val heroGlassPanel: Boolean,
    val heroGlassPanelColor: Color,
    val heroGlassBorderColor: Color
)

internal fun foxFlixHomeStylePresentation(style: FoxFlixHomeStyle) = when (style) {
    FoxFlixHomeStyle.ORIGINAL -> FoxFlixHomeStylePresentation(
        1.08f, 1.34f, 0.84f, 1.24f, 0.84f, 1.34f, 2.1f, 0.52f, 0.49f,
        24.dp, 0.52f, 320, 420, Color(0xFFFF8A3D), Color(0xFF202833), 0.10f, false,
        Color(0x00000000), Color(0x00000000)
    )
    FoxFlixHomeStyle.NETFLIX -> FoxFlixHomeStylePresentation(
        1.12f, 1.26f, 0.82f, 1.20f, 0.86f, 1.18f, 1.95f, 0.55f, 0.55f,
        16.dp, 0.46f, 240, 300, Color(0xFFE50914), Color(0xFF090909), 0.20f, false,
        Color(0x00000000), Color(0x00000000)
    )
    FoxFlixHomeStyle.CINEMATIC_GLASS -> FoxFlixHomeStylePresentation(
        1.04f, 1.52f, 0.80f, 1.32f, 0.94f, 1.46f, 2.24f, 0.45f, 0.45f,
        32.dp, 0.58f, 420, 520, Color(0xFF18364A), Color(0xFFB18A55), 0.24f, true,
        Color(0xB31A2633), Color.White.copy(alpha = 0.20f)
    )
}

/** Style-level behavior is centralized so the TV home and regression tests share the same rules. */
internal fun foxFlixHomeStyleUsesLandscapePosters(
    style: FoxFlixHomeStyle,
    originalLandscapePostersEnabled: Boolean
): Boolean = when (style) {
    FoxFlixHomeStyle.ORIGINAL -> originalLandscapePostersEnabled
    FoxFlixHomeStyle.NETFLIX -> false
    FoxFlixHomeStyle.CINEMATIC_GLASS -> true
}

internal fun foxFlixHomeStyleUsesFullScreenBackdrop(
    style: FoxFlixHomeStyle,
    originalFullScreenBackdropEnabled: Boolean
): Boolean = when (style) {
    FoxFlixHomeStyle.ORIGINAL -> originalFullScreenBackdropEnabled
    FoxFlixHomeStyle.NETFLIX, FoxFlixHomeStyle.CINEMATIC_GLASS -> true
}
