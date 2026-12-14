package com.redmcid.pastelthemekit.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

public class ThemeTokensTest {
    private val palettes = listOf(
        AppPalette.Blue,
        AppPalette.Red,
        AppPalette.Green,
        AppPalette.Monochrome,
        AppPalette.Dynamic,
    )

    @Test
    public fun contentColorsMeetMinimumContrastForEveryPaletteAndMode(): Unit {
        for (palette in palettes) {
            for (darkTheme in listOf(false, true)) {
                val tokens = paletteTokens(palette, darkTheme)
                for (color in listOf(tokens.soft, tokens.mid, tokens.strong, tokens.background)) {
                    assertTrue(
                        "$palette dark=$darkTheme color=$color",
                        contrast(contentColorFor(color), color) >= 4.5,
                    )
                }
            }
        }
    }

    @Test
    public fun dynamicPaletteFallsBackToBlueBelowAndroid12(): Unit {
        for (darkTheme in listOf(false, true)) {
            val dynamicScheme = resolveColorScheme(
                palette = AppPalette.Dynamic,
                darkTheme = darkTheme,
                context = null,
                sdkInt = 30,
            )
            val blueScheme = paletteTokens(AppPalette.Blue, darkTheme).toColorScheme(darkTheme)

            assertEquals(blueScheme, dynamicScheme)
        }
    }

    @Test
    public fun tokenContrastAgainstBackgroundIncreasesFromSoftToStrong(): Unit {
        for (palette in palettes) {
            for (darkTheme in listOf(false, true)) {
                val tokens = paletteTokens(palette, darkTheme)
                val softContrast = contrast(tokens.soft, tokens.background)
                val midContrast = contrast(tokens.mid, tokens.background)
                val strongContrast = contrast(tokens.strong, tokens.background)

                assertTrue("$palette dark=$darkTheme", softContrast < midContrast)
                assertTrue("$palette dark=$darkTheme", midContrast < strongContrast)
            }
        }
    }
}
