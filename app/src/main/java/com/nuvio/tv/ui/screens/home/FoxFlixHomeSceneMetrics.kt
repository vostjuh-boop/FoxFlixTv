package com.nuvio.tv.ui.screens.home

import com.nuvio.tv.domain.model.FoxFlixHomeStyle

/** Geometry shared by the hero and content rails so the complete Home scene adapts together. */
internal data class FoxFlixHomeSceneMetrics(
    val viewportScale: Float,
    val heroCopyWidthFraction: Float,
    val heroToRowsGapDp: Float,
    val rowsViewportFraction: Float
)

/**
 * One shared viewport scale keeps hero geometry and rail rhythm in sync on different TVs.
 * The clamp protects compact displays and unusually wide panels from extreme layouts.
 */
internal fun foxFlixHomeViewportScale(viewportWidthDp: Float): Float =
    (viewportWidthDp / 1280f).coerceIn(0.86f, 1.14f)

/**
 * Slightly scales the scene rhythm for compact and wide TV panels. Values are clamped
 * so unusual display sizes cannot make the hero overwhelm the rails or vice versa.
 */
internal fun foxFlixHomeSceneMetrics(
    style: FoxFlixHomeStyle,
    viewportWidthDp: Float,
    useLandscapePosters: Boolean
): FoxFlixHomeSceneMetrics {
    val viewportScale = foxFlixHomeViewportScale(viewportWidthDp)
    // Reuse the canonical style tokens used by the hero presentation itself.
    // This prevents scene geometry and hero controls from drifting apart as styles evolve.
    val baseCopyWidth = foxFlixHeroCopyWidthFraction(style)
    val baseHeroGap = foxFlixHeroToRowsGapDp(style)
    val baseRowsFraction = when (style) {
        FoxFlixHomeStyle.ORIGINAL -> if (useLandscapePosters) 0.49f else 0.52f
        FoxFlixHomeStyle.NETFLIX -> if (useLandscapePosters) 0.55f else 0.55f
        FoxFlixHomeStyle.CINEMATIC_GLASS -> if (useLandscapePosters) 0.45f else 0.45f
    }
    return FoxFlixHomeSceneMetrics(
        viewportScale = viewportScale,
        heroCopyWidthFraction = (baseCopyWidth + (viewportScale - 1f) * 0.12f).coerceIn(0.44f, 0.64f),
        heroToRowsGapDp = (baseHeroGap * viewportScale).coerceIn(14f, 40f),
        rowsViewportFraction = (baseRowsFraction + (viewportScale - 1f) * 0.12f).coerceIn(0.42f, 0.58f)
    )
}
