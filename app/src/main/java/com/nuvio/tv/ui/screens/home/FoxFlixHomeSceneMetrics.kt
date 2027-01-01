package com.nuvio.tv.ui.screens.home

import com.nuvio.tv.domain.model.FoxFlixHomeStyle

/** Geometry shared by the hero and content rails so the complete Home scene adapts together. */
internal data class FoxFlixHomeSceneMetrics(
    val heroCopyWidthFraction: Float,
    val heroToRowsGapDp: Float,
    val rowsViewportFraction: Float
)

/**
 * Slightly scales the scene rhythm for compact and wide TV panels. Values are clamped
 * so unusual display sizes cannot make the hero overwhelm the rails or vice versa.
 */
internal fun foxFlixHomeSceneMetrics(
    style: FoxFlixHomeStyle,
    viewportWidthDp: Float,
    useLandscapePosters: Boolean
): FoxFlixHomeSceneMetrics {
    val viewportScale = (viewportWidthDp / 1280f).coerceIn(0.86f, 1.14f)
    val baseCopyWidth = when (style) {
        FoxFlixHomeStyle.ORIGINAL -> 0.54f
        FoxFlixHomeStyle.NETFLIX -> 0.48f
        FoxFlixHomeStyle.CINEMATIC_GLASS -> 0.60f
    }
    val baseHeroGap = when (style) {
        FoxFlixHomeStyle.ORIGINAL -> 22f
        FoxFlixHomeStyle.NETFLIX -> 18f
        FoxFlixHomeStyle.CINEMATIC_GLASS -> 34f
    }
    val baseRowsFraction = when (style) {
        FoxFlixHomeStyle.ORIGINAL -> if (useLandscapePosters) 0.49f else 0.52f
        FoxFlixHomeStyle.NETFLIX -> if (useLandscapePosters) 0.55f else 0.55f
        FoxFlixHomeStyle.CINEMATIC_GLASS -> if (useLandscapePosters) 0.45f else 0.45f
    }
    return FoxFlixHomeSceneMetrics(
        heroCopyWidthFraction = (baseCopyWidth + (viewportScale - 1f) * 0.12f).coerceIn(0.44f, 0.64f),
        heroToRowsGapDp = (baseHeroGap * viewportScale).coerceIn(14f, 40f),
        rowsViewportFraction = (baseRowsFraction + (viewportScale - 1f) * 0.12f).coerceIn(0.42f, 0.58f)
    )
}
