package com.nuvio.tv.ui.screens.home

import androidx.compose.ui.graphics.Color
import com.nuvio.tv.domain.model.FoxFlixHomeStyle
import com.nuvio.tv.domain.model.FocusedPosterTrailerPlaybackTarget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FoxFlixHomeStylePresentationTest {
    @Test fun focusRingGlideTimingIsTvFriendlyAndStyleSpecific() {
        val durations = FoxFlixHomeStyle.entries.map(::foxFlixFocusGlideDurationMillis)
        assertEquals(3, durations.distinct().size)
        assertTrue(durations.all { it in 120..260 })
        assertTrue(foxFlixFocusGlideDurationMillis(FoxFlixHomeStyle.NETFLIX) < foxFlixFocusGlideDurationMillis(FoxFlixHomeStyle.ORIGINAL))
        assertTrue(foxFlixFocusGlideDurationMillis(FoxFlixHomeStyle.ORIGINAL) < foxFlixFocusGlideDurationMillis(FoxFlixHomeStyle.CINEMATIC_GLASS))
    }

    @Test fun posterFocusMotionUsesOneStyleSpecificSpringAndSuppressesLiftDuringFastScroll() {
        val styles = FoxFlixHomeStyle.entries
        val motions = styles.map(::foxFlixPosterFocusMotion)

        assertEquals(3, motions.distinct().size)
        assertTrue(motions.all { it.dampingRatio in 0.7f..1.0f && it.stiffness in 300f..900f })
        styles.forEach { style ->
            assertEquals(1f, foxFlixPosterFocusScaleTarget(style, focused = false, fastScrolling = false))
            assertEquals(1f, foxFlixPosterFocusScaleTarget(style, focused = true, fastScrolling = true))
            assertEquals(0f, foxFlixPosterFocusLiftTarget(style, focused = true, fastScrolling = true))
            assertEquals(foxFlixPosterFocusScale(style),
                foxFlixPosterFocusScaleTarget(style, focused = true, fastScrolling = false))
            assertEquals(foxFlixPosterFocusLiftDp(style),
                foxFlixPosterFocusLiftTarget(style, focused = true, fastScrolling = false))
        }
    }

    @Test fun posterFocusScaleAndLiftStayWithinTvSafeBoundsForEveryStyle() {
        val styles = FoxFlixHomeStyle.entries
        val scales = styles.map(::foxFlixPosterFocusScale)
        val lifts = styles.map(::foxFlixPosterFocusLiftDp)

        assertEquals(3, scales.distinct().size)
        assertTrue(scales.all { it in 1.0f..1.08f })
        assertTrue(lifts.all { it in -4f..0f })
        assertTrue(foxFlixPosterFocusScale(FoxFlixHomeStyle.NETFLIX) < foxFlixPosterFocusScale(FoxFlixHomeStyle.CINEMATIC_GLASS))
        assertTrue(foxFlixPosterFocusScale(FoxFlixHomeStyle.ORIGINAL) < foxFlixPosterFocusScale(FoxFlixHomeStyle.CINEMATIC_GLASS))
    }

    @Test fun posterBadgesTitlesAndProgressUseReadableTvDimensions() {
        val styles = FoxFlixHomeStyle.entries
        val badgeWidths = styles.map(::foxFlixPosterBadgeMaxWidthDp)
        val titleWidths = styles.map(::foxFlixPosterTitleWidthFraction)
        val progressHeights = styles.map(::foxFlixPosterProgressHeightDp)

        assertEquals(3, badgeWidths.distinct().size)
        assertTrue(badgeWidths.all { it in 120f..180f })
        assertTrue(titleWidths.all { it in 0.60f..0.72f })
        assertEquals(3, titleWidths.distinct().size)
        assertTrue(progressHeights.all { it in 3f..4.5f })
        assertTrue(foxFlixPosterProgressHeightDp(FoxFlixHomeStyle.CINEMATIC_GLASS) >=
            foxFlixPosterProgressHeightDp(FoxFlixHomeStyle.ORIGINAL))
    }

    @Test fun posterTitleArtworkAndTextShareReadableStyleSpecificWidth() {
        val widths = FoxFlixHomeStyle.entries.map(::foxFlixPosterTitleWidthFraction)

        assertEquals(3, widths.distinct().size)
        assertTrue(widths.all { it in 0.64f..0.72f })
        assertTrue(foxFlixPosterTitleWidthFraction(FoxFlixHomeStyle.NETFLIX) <
            foxFlixPosterTitleWidthFraction(FoxFlixHomeStyle.ORIGINAL))
        assertTrue(foxFlixPosterTitleWidthFraction(FoxFlixHomeStyle.CINEMATIC_GLASS) >
            foxFlixPosterTitleWidthFraction(FoxFlixHomeStyle.ORIGINAL))
    }

    @Test fun homeRailSpacingAndHeadingScaleStayTvFriendlyAcrossStyles() {
        val styles = FoxFlixHomeStyle.entries
        val rowSpacing = styles.map(::foxFlixHomeRowBottomSpacingDp)
        val railSpacing = styles.map(::foxFlixHomeRailSpacingDp)
        val titleScale = styles.map(::foxFlixHomeRowTitleScale)

        assertEquals(3, rowSpacing.distinct().size)
        assertTrue(rowSpacing.all { it in 8f..28f })
        assertEquals(3, railSpacing.distinct().size)
        assertTrue(railSpacing.all { it in 8f..30f })
        assertEquals(3, titleScale.distinct().size)
        assertTrue(titleScale.all { it in 1.0f..1.12f })
        assertTrue(foxFlixHomeRailSpacingDp(FoxFlixHomeStyle.NETFLIX) <
            foxFlixHomeRailSpacingDp(FoxFlixHomeStyle.CINEMATIC_GLASS))
    }

    @Test fun rowHeadingSpacingStaysDistinctAndWithinTvSafeBounds() {
        val styles = FoxFlixHomeStyle.entries
        val gaps = styles.map { foxFlixHomeRowTitleBottomSpacingDp(it, 14f) }

        assertEquals(3, gaps.distinct().size)
        assertTrue(gaps.all { it in 6f..24f })
        assertTrue(foxFlixHomeRowTitleBottomSpacingDp(FoxFlixHomeStyle.NETFLIX, 14f) <
            foxFlixHomeRowTitleBottomSpacingDp(FoxFlixHomeStyle.ORIGINAL, 14f))
        assertTrue(foxFlixHomeRowTitleBottomSpacingDp(FoxFlixHomeStyle.CINEMATIC_GLASS, 14f) >
            foxFlixHomeRowTitleBottomSpacingDp(FoxFlixHomeStyle.ORIGINAL, 14f))
        assertEquals(6f, foxFlixHomeRowTitleBottomSpacingDp(FoxFlixHomeStyle.NETFLIX, 0f))
        assertEquals(24f, foxFlixHomeRowTitleBottomSpacingDp(FoxFlixHomeStyle.CINEMATIC_GLASS, 40f))
    }


    @Test fun homeRailGeometryScalesAsOneSystemAcrossTvViewports() {
        val style = FoxFlixHomeStyle.CINEMATIC_GLASS
        val compact = foxFlixHomeRailMetrics(style, 960f, 14f)
        val reference = foxFlixHomeRailMetrics(style, 1280f, 14f)
        val large = foxFlixHomeRailMetrics(style, 1920f, 14f)

        assertEquals(0.86f, compact.viewportScale)
        assertEquals(1f, reference.viewportScale)
        assertEquals(1.14f, large.viewportScale)
        assertTrue(compact.rowBottomSpacingDp < reference.rowBottomSpacingDp)
        assertTrue(reference.rowBottomSpacingDp < large.rowBottomSpacingDp)
        assertTrue(compact.cardSpacingDp < reference.cardSpacingDp)
        assertTrue(reference.cardSpacingDp < large.cardSpacingDp)
        assertTrue(compact.titleScale in 1f..1.13f)
        assertTrue(large.titleScale in 1f..1.13f)
        assertTrue(listOf(compact, reference, large).all {
            it.rowBottomSpacingDp in 8f..28f &&
                it.cardSpacingDp in 8f..30f &&
                it.titleBottomSpacingDp in 6f..24f
        })
    }

    @Test fun homeRailGeometryPreservesDistinctStyleIdentityAtReferenceViewport() {
        val metrics = FoxFlixHomeStyle.entries.map {
            foxFlixHomeRailMetrics(it, 1280f, 14f)
        }

        assertEquals(3, metrics.map { it.rowBottomSpacingDp }.distinct().size)
        assertEquals(3, metrics.map { it.cardSpacingDp }.distinct().size)
        assertEquals(3, metrics.map { it.titleScale }.distinct().size)
        assertEquals(3, metrics.map { it.titleBottomSpacingDp }.distinct().size)
    }

    @Test fun heroCopyAndBackdropPresentationStayReadableAcrossStyles() {
        val styles = FoxFlixHomeStyle.entries
        val widths = styles.map(::foxFlixHeroCopyWidthFraction)
        val gaps = styles.map(::foxFlixHeroToRowsGapDp)
        val shades = styles.map(::foxFlixHeroBackdropShadeAlpha)

        assertEquals(3, widths.distinct().size)
        assertTrue(widths.all { it in 0.45f..0.65f })
        assertEquals(3, gaps.distinct().size)
        assertTrue(gaps.all { it in 14f..40f })
        assertEquals(3, shades.distinct().size)
        assertTrue(shades.all { it in 0.25f..0.55f })
        assertTrue(foxFlixHeroCopyWidthFraction(FoxFlixHomeStyle.CINEMATIC_GLASS) >
            foxFlixHeroCopyWidthFraction(FoxFlixHomeStyle.NETFLIX))
    }

    @Test fun heroActionButtonsUseDistinctTvSafeStyleTreatments() {
        val styles = FoxFlixHomeStyle.entries
        val focusedScales = styles.map { foxFlixHeroActionFocusScale(it, true) }
        val borderWidths = styles.map { foxFlixHeroActionFocusBorderWidthDp(it, true) }
        val cornerRadii = styles.map(::foxFlixHeroActionCornerRadiusDp)

        assertEquals(3, focusedScales.distinct().size)
        assertTrue(focusedScales.all { it in 1.02f..1.07f })
        assertEquals(3, borderWidths.distinct().size)
        assertTrue(borderWidths.all { it in 1.5f..3f })
        assertEquals(3, cornerRadii.distinct().size)
        assertTrue(cornerRadii.all { it in 10f..28f })
        assertTrue(styles.all { foxFlixHeroActionFocusScale(it, false) == 1f })
        assertTrue(foxFlixHeroActionFocusBorderWidthDp(FoxFlixHomeStyle.CINEMATIC_GLASS, true) >
            foxFlixHeroActionFocusBorderWidthDp(FoxFlixHomeStyle.ORIGINAL, true))
    }

    @Test fun heroGlassPanelGeometryIsDistinctAndTvSafeAcrossStyles() {
        val styles = FoxFlixHomeStyle.entries
        val corners = styles.map(::foxFlixHeroGlassCornerRadiusDp)
        val horizontal = styles.map(::foxFlixHeroGlassHorizontalPaddingDp)
        val vertical = styles.map(::foxFlixHeroGlassVerticalPaddingDp)

        assertEquals(3, corners.distinct().size)
        assertTrue(corners.all { it in 8f..24f })
        assertEquals(3, horizontal.distinct().size)
        assertTrue(horizontal.all { it in 8f..20f })
        assertEquals(3, vertical.distinct().size)
        assertTrue(vertical.all { it in 4f..14f })
        assertTrue(foxFlixHeroGlassHorizontalPaddingDp(FoxFlixHomeStyle.CINEMATIC_GLASS) >
            foxFlixHeroGlassHorizontalPaddingDp(FoxFlixHomeStyle.NETFLIX))
    }

    @Test fun cardFocusAndCaptionSpacingStayDistinctAndTvSafeAcrossStyles() {
        val styles = listOf(
            FoxFlixHomeStyle.ORIGINAL,
            FoxFlixHomeStyle.NETFLIX,
            FoxFlixHomeStyle.CINEMATIC_GLASS
        )
        val borderWidths = styles.map(::foxFlixCardFocusBorderWidthDp)
        val captionGaps = styles.map(::foxFlixPosterCaptionGapDp)

        assertEquals(3, borderWidths.distinct().size)
        assertEquals(3, captionGaps.distinct().size)
        assertTrue(borderWidths.all { it in 1.5f..3f })
        assertTrue(captionGaps.all { it in 4f..12f })
    }

    @Test fun landscapeCardGeometryIsConsistentAcrossHomeStyles() {
        val ratios = FoxFlixHomeStyle.entries.map(::foxFlixLandscapeCardAspectRatio)

        assertEquals(3, ratios.distinct().size)
        assertTrue(ratios.all { it in 1.65f..1.85f })
        assertTrue(foxFlixLandscapeCardAspectRatio(FoxFlixHomeStyle.CINEMATIC_GLASS) <
            foxFlixLandscapeCardAspectRatio(FoxFlixHomeStyle.NETFLIX))
        assertTrue(foxFlixLandscapeCardAspectRatio(FoxFlixHomeStyle.NETFLIX) <
            foxFlixLandscapeCardAspectRatio(FoxFlixHomeStyle.ORIGINAL))
    }

    @Test fun posterAndCollectionCornersFollowTheSelectedFoxFlixStyle() {
        val original = foxFlixPosterCornerRadiusDp(FoxFlixHomeStyle.ORIGINAL, 16f)
        val netflix = foxFlixPosterCornerRadiusDp(FoxFlixHomeStyle.NETFLIX, 16f)
        val glass = foxFlixPosterCornerRadiusDp(FoxFlixHomeStyle.CINEMATIC_GLASS, 16f)

        assertEquals(16f, original)
        assertEquals(9f, netflix)
        assertEquals(22f, glass)
        assertEquals(3, listOf(original, netflix, glass).distinct().size)
        assertTrue(listOf(original, netflix, glass).all { it in 8f..24f })
    }

    @Test fun posterFocusScaleNeverExceedsAvailableTvEdgeGutters() {
        val style = FoxFlixHomeStyle.CINEMATIC_GLASS
        val desired = foxFlixPosterFocusScale(style)
        val safe = foxFlixPosterFocusScaleWithinGutters(
            style, focused = true, fastScrolling = false,
            cardWidthDp = 200f, leadingGutterDp = 6f, trailingGutterDp = 10f
        )
        assertEquals(1.06f, safe, 0.0001f)
        assertTrue(safe <= desired)
        assertEquals(1f, foxFlixPosterFocusScaleWithinGutters(
            style, true, false, 200f, 0f, 12f
        ))
        assertEquals(1f, foxFlixPosterFocusScaleWithinGutters(
            style, true, false, 200f, 12f, 0f
        ))
        assertEquals(1f, foxFlixPosterFocusScaleWithinGutters(
            style, true, false, 200f, 12f, 12f
        ).coerceAtMost(1.12f), 0.0001f)
        assertEquals(1f, foxFlixPosterFocusScaleWithinGutters(
            style, true, true, 200f, 0f, 0f
        ))
        assertEquals(1f, foxFlixPosterFocusScaleWithinGutters(
            style, true, false, 0f, 12f, 12f
        ))
    }

    @Test fun focusedPosterDepthIsStyleSpecificAndDisabledWhenIdle() {
        val styles = FoxFlixHomeStyle.entries
        val focused = styles.map { foxFlixPosterFocusShadowElevationDp(it, true) }
        val idle = styles.map { foxFlixPosterFocusShadowElevationDp(it, false) }

        assertEquals(3, focused.distinct().size)
        assertTrue(focused.all { it in 1f..6f })
        assertTrue(idle.all { it == 0f })
        assertTrue(foxFlixPosterFocusShadowElevationDp(FoxFlixHomeStyle.CINEMATIC_GLASS, true) >
            foxFlixPosterFocusShadowElevationDp(FoxFlixHomeStyle.NETFLIX, true))
    }

    @Test fun heroActionsAndTitleMotionStayStyleSpecificAndTvResponsive() {
        val styles = FoxFlixHomeStyle.entries
        val actionGaps = styles.map(::foxFlixHeroActionSpacingDp)
        val titleDurations = styles.map(::foxFlixHeroTitleTransitionMillis)

        assertEquals(3, actionGaps.distinct().size)
        assertTrue(actionGaps.all { it in 8f..20f })
        assertEquals(3, titleDurations.distinct().size)
        assertTrue(titleDurations.all { it in 180..400 })
        assertTrue(foxFlixHeroActionSpacingDp(FoxFlixHomeStyle.CINEMATIC_GLASS) >
            foxFlixHeroActionSpacingDp(FoxFlixHomeStyle.NETFLIX))
        assertTrue(foxFlixHeroTitleTransitionMillis(FoxFlixHomeStyle.NETFLIX) <
            foxFlixHeroTitleTransitionMillis(FoxFlixHomeStyle.ORIGINAL))
    }

    @Test fun homeCardGeometrySharesViewportScaleAndStyleAspectRatios() {
        val widths = listOf(960f, 1280f, 1920f)
        FoxFlixHomeStyle.entries.forEach { style ->
            val metrics = widths.map { width -> foxFlixHomeCardLayoutMetrics(style, width) }
            assertEquals(foxFlixHomeViewportScale(960f), metrics[0].viewportScale)
            assertEquals(1f, metrics[1].viewportScale)
            assertEquals(foxFlixHomeViewportScale(1920f), metrics[2].viewportScale)
            assertTrue(metrics.all { it.viewportScale in 0.86f..1.14f })
            assertTrue(metrics.all { it.landscapeAspectRatio in 1.65f..1.85f })
            assertEquals(foxFlixLandscapeCardAspectRatio(style), metrics[1].landscapeAspectRatio)
        }
        val ratios = FoxFlixHomeStyle.entries.map {
            foxFlixHomeCardLayoutMetrics(it, 1280f).landscapeAspectRatio
        }
        assertEquals(3, ratios.distinct().size)
    }

    @Test fun posterStyleMetricsKeepArtworkAndFocusTreatmentUnifiedAcrossStyles() {
        val styles = FoxFlixHomeStyle.entries
        val metrics = styles.map { foxFlixPosterStyleMetrics(it, originalCornerRadiusDp = 16f) }

        assertEquals(3, metrics.map { it.cornerRadiusDp }.distinct().size)
        assertEquals(3, metrics.map { it.landscapeAspectRatio }.distinct().size)
        assertEquals(3, metrics.map { it.focusScale }.distinct().size)
        assertEquals(3, metrics.map { it.focusLiftDp }.distinct().size)
        assertEquals(3, metrics.map { it.focusShadowElevationDp }.distinct().size)
        assertEquals(3, metrics.map { it.focusBorderWidthDp }.distinct().size)
        assertTrue(metrics.all { it.titleWidthFraction in 0.60f..0.72f })
        assertTrue(metrics.all { it.captionGapDp in 4f..12f })
        assertTrue(metrics.all { it.progressHeightDp in 3f..4.5f })
        assertTrue(metrics.all { it.badgeMaxWidthDp in 120f..180f })
        assertTrue(metrics.all { it.landscapeAspectRatio in 1.65f..1.85f })
        assertEquals(16f, metrics.first().cornerRadiusDp)
        assertEquals(9f, metrics[1].cornerRadiusDp)
        assertEquals(22f, metrics[2].cornerRadiusDp)
    }

    @Test fun focusedPosterExpansionOnlyRunsForTheConfiguredExpandedTrailerMode() {
        assertFalse(focusedPosterGrows(false, false, FocusedPosterTrailerPlaybackTarget.EXPANDED_CARD))
        assertFalse(focusedPosterGrows(true, true, FocusedPosterTrailerPlaybackTarget.HERO_MEDIA))
        assertTrue(focusedPosterGrows(true, false, FocusedPosterTrailerPlaybackTarget.FEATHERED_WINDOW))
        assertTrue(focusedPosterGrows(true, true, FocusedPosterTrailerPlaybackTarget.EXPANDED_CARD))
    }

    @Test fun everyStyleUsesValidTvLayoutBounds() {
        FoxFlixHomeStyle.entries.forEach { style ->
            val presentation = foxFlixHomeStylePresentation(style)
            assertTrue(presentation.portraitPosterScale > 0f)
            assertTrue(presentation.landscapePosterScale > 0f)
            assertTrue(presentation.portraitWidthFactor > 0f)
            assertTrue(presentation.landscapeWidthFactor > 0f)
            assertTrue(presentation.portraitHeightFactor > 0f)
            assertTrue(presentation.continueWatchingScale > 0f)
            assertTrue(presentation.continueWatchingWideWidthFactor > 0f)
            assertTrue(presentation.portraitRowsViewportFraction in 0f..1f)
            assertTrue(presentation.landscapeRowsViewportFraction in 0f..1f)
            assertTrue(presentation.heroTextWidthFraction in 0f..1f)
            assertTrue(presentation.heroToRowsGap.value >= 0f)
        }
    }

    @Test fun eachHomeStyleHasADistinctVisualLayout() {
        val original = foxFlixHomeStylePresentation(FoxFlixHomeStyle.ORIGINAL)
        val netflix = foxFlixHomeStylePresentation(FoxFlixHomeStyle.NETFLIX)
        val glass = foxFlixHomeStylePresentation(FoxFlixHomeStyle.CINEMATIC_GLASS)

        assertNotEquals(original.portraitPosterScale, netflix.portraitPosterScale)
        assertNotEquals(netflix.landscapePosterScale, glass.landscapePosterScale)
        assertNotEquals(original.portraitWidthFactor, glass.portraitWidthFactor)
        assertNotEquals(original.heroToRowsGap, netflix.heroToRowsGap)
        assertNotEquals(netflix.heroTextWidthFraction, glass.heroTextWidthFraction)
        assertNotEquals(original.portraitRowsViewportFraction, glass.portraitRowsViewportFraction)
    }


    @Test fun eachStyleAppliesItsExpectedPosterOrientationAndHeroBackdrop() {
        assertFalse(foxFlixHomeStyleUsesLandscapePosters(FoxFlixHomeStyle.ORIGINAL, false))
        assertTrue(foxFlixHomeStyleUsesLandscapePosters(FoxFlixHomeStyle.ORIGINAL, true))
        assertFalse(foxFlixHomeStyleUsesLandscapePosters(FoxFlixHomeStyle.NETFLIX, true))
        assertTrue(foxFlixHomeStyleUsesLandscapePosters(FoxFlixHomeStyle.CINEMATIC_GLASS, false))

        assertFalse(foxFlixHomeStyleUsesFullScreenBackdrop(FoxFlixHomeStyle.ORIGINAL, false))
        assertTrue(foxFlixHomeStyleUsesFullScreenBackdrop(FoxFlixHomeStyle.ORIGINAL, true))
        assertTrue(foxFlixHomeStyleUsesFullScreenBackdrop(FoxFlixHomeStyle.NETFLIX, false))
        assertTrue(foxFlixHomeStyleUsesFullScreenBackdrop(FoxFlixHomeStyle.CINEMATIC_GLASS, false))
    }

    @Test fun allThreeStylesKeepTheirDistinctPosterAndHeroGeometry() {
        val styles = FoxFlixHomeStyle.entries.map(::foxFlixHomeStylePresentation)
        assertEquals(3, styles.map { it.portraitPosterScale }.distinct().size)
        assertEquals(3, styles.map { it.landscapePosterScale }.distinct().size)
        assertEquals(3, styles.map { it.heroToRowsGap }.distinct().size)
        assertEquals(3, styles.map { it.heroTextWidthFraction }.distinct().size)
        assertTrue(styles.all { it.portraitRowsViewportFraction in 0.4f..0.6f })
        assertTrue(styles.all { it.landscapeRowsViewportFraction in 0.4f..0.6f })
    }

    @Test fun eachStyleHasDistinctBackdropIdentityAndGlassTreatment() {
        val original = foxFlixHomeStylePresentation(FoxFlixHomeStyle.ORIGINAL)
        val netflix = foxFlixHomeStylePresentation(FoxFlixHomeStyle.NETFLIX)
        val glass = foxFlixHomeStylePresentation(FoxFlixHomeStyle.CINEMATIC_GLASS)

        assertEquals(3, listOf(
            original.backdropStartTint,
            netflix.backdropStartTint,
            glass.backdropStartTint
        ).distinct().size)
        assertEquals(3, listOf(
            original.backdropEndTint,
            netflix.backdropEndTint,
            glass.backdropEndTint
        ).distinct().size)
        assertTrue(original.backdropTintAlpha in 0f..0.15f)
        assertTrue(netflix.backdropTintAlpha > original.backdropTintAlpha)
        assertTrue(glass.backdropTintAlpha > netflix.backdropTintAlpha)
        assertFalse(original.heroGlassPanel)
        assertFalse(netflix.heroGlassPanel)
        assertTrue(glass.heroGlassPanel)
        assertEquals(Color(0xB31A2633), glass.heroGlassPanelColor)
        assertEquals(Color.White.copy(alpha = 0.20f), glass.heroGlassBorderColor)
        assertEquals(Color(0x00000000), original.heroGlassPanelColor)
        assertEquals(Color(0x00000000), netflix.heroGlassPanelColor)
    }

    @Test fun eachStyleHasItsOwnTvMotionTiming() {
        val original = foxFlixHomeStylePresentation(FoxFlixHomeStyle.ORIGINAL)
        val netflix = foxFlixHomeStylePresentation(FoxFlixHomeStyle.NETFLIX)
        val glass = foxFlixHomeStylePresentation(FoxFlixHomeStyle.CINEMATIC_GLASS)

        assertEquals(3, listOf(
            original.layoutTransitionDurationMillis,
            netflix.layoutTransitionDurationMillis,
            glass.layoutTransitionDurationMillis
        ).distinct().size)
        assertEquals(3, listOf(
            original.heroContentFadeDurationMillis,
            netflix.heroContentFadeDurationMillis,
            glass.heroContentFadeDurationMillis
        ).distinct().size)
        listOf(original, netflix, glass).forEach {
            assertTrue(it.layoutTransitionDurationMillis in 180..500)
            assertTrue(it.heroContentFadeDurationMillis in 250..600)
        }
        assertTrue(netflix.layoutTransitionDurationMillis < original.layoutTransitionDurationMillis)
        assertTrue(original.layoutTransitionDurationMillis < glass.layoutTransitionDurationMillis)
    }

    @Test fun netflixKeepsCompactHeroAndCinematicGlassGetsMoreBreathingRoom() {
        val netflix = foxFlixHomeStylePresentation(FoxFlixHomeStyle.NETFLIX)
        val glass = foxFlixHomeStylePresentation(FoxFlixHomeStyle.CINEMATIC_GLASS)

        assertEquals(0.46f, netflix.heroTextWidthFraction)
        assertEquals(16, netflix.heroToRowsGap.value.toInt())
        assertEquals(0.58f, glass.heroTextWidthFraction)
        assertEquals(32, glass.heroToRowsGap.value.toInt())
    }
    @Test fun homeSceneGeometryAdaptsTogetherAcrossTvViewportSizes() {
        val style = FoxFlixHomeStyle.CINEMATIC_GLASS
        val compact = foxFlixHomeSceneMetrics(style, 960f, useLandscapePosters = true)
        val reference = foxFlixHomeSceneMetrics(style, 1280f, useLandscapePosters = true)
        val wide = foxFlixHomeSceneMetrics(style, 1920f, useLandscapePosters = true)

        assertTrue(compact.heroCopyWidthFraction < reference.heroCopyWidthFraction)
        assertTrue(reference.heroCopyWidthFraction < wide.heroCopyWidthFraction)
        assertTrue(compact.heroToRowsGapDp < reference.heroToRowsGapDp)
        assertTrue(reference.heroToRowsGapDp < wide.heroToRowsGapDp)
        assertTrue(compact.rowsViewportFraction < reference.rowsViewportFraction)
        assertTrue(reference.rowsViewportFraction < wide.rowsViewportFraction)
        assertTrue(listOf(compact, reference, wide).all {
            it.heroCopyWidthFraction in 0.44f..0.64f &&
                it.heroToRowsGapDp in 14f..40f &&
                it.rowsViewportFraction in 0.42f..0.58f
        })
    }

    @Test fun homeSceneGeometryKeepsAllThreeStylesDistinctAtReferenceTvWidth() {
        val scenes = FoxFlixHomeStyle.entries.map {
            foxFlixHomeSceneMetrics(it, 1280f, useLandscapePosters = it == FoxFlixHomeStyle.CINEMATIC_GLASS)
        }

        assertEquals(3, scenes.map { it.heroCopyWidthFraction }.distinct().size)
        assertEquals(3, scenes.map { it.heroToRowsGapDp }.distinct().size)
        assertEquals(3, scenes.map { it.rowsViewportFraction }.distinct().size)
    }

    @Test fun heroSceneAndRailMetricsShareOneViewportScaleAndStyleTokens() {
        val widths = listOf(960f, 1280f, 1920f)
        FoxFlixHomeStyle.entries.forEach { style ->
            widths.forEach { width ->
                val expectedScale = foxFlixHomeViewportScale(width)
                val scene = foxFlixHomeSceneMetrics(
                    style = style,
                    viewportWidthDp = width,
                    useLandscapePosters = style == FoxFlixHomeStyle.CINEMATIC_GLASS
                )
                val rails = foxFlixHomeRailMetrics(style, width, 14f)

                assertEquals(expectedScale, scene.viewportScale)
                assertEquals(expectedScale, rails.viewportScale)
                assertTrue(scene.heroCopyWidthFraction in 0.44f..0.64f)
                assertTrue(scene.heroToRowsGapDp in 14f..40f)
                assertTrue(scene.rowsViewportFraction in 0.42f..0.58f)
            }
            val reference = foxFlixHomeSceneMetrics(style, 1280f, useLandscapePosters = false)
            assertEquals(foxFlixHeroCopyWidthFraction(style), reference.heroCopyWidthFraction)
            assertEquals(foxFlixHeroToRowsGapDp(style), reference.heroToRowsGapDp)
        }
    }

}
