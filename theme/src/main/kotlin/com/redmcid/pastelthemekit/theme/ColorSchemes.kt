package com.redmcid.pastelthemekit.theme

import android.content.Context
import android.os.Build
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme

internal fun PaletteTokens.toColorScheme(dark: Boolean): ColorScheme {
    val backgroundContent = contentColorFor(background)
    val softContent = contentColorFor(soft)
    val midContent = contentColorFor(mid)
    val strongContent = contentColorFor(strong)
    val defaultScheme = if (dark) darkColorScheme() else lightColorScheme()

    return defaultScheme.copy(
        primary = strong,
        onPrimary = strongContent,
        primaryContainer = soft,
        onPrimaryContainer = softContent,
        secondary = mid,
        onSecondary = midContent,
        secondaryContainer = soft,
        onSecondaryContainer = softContent,
        tertiary = mid,
        onTertiary = midContent,
        tertiaryContainer = soft,
        onTertiaryContainer = softContent,
        background = background,
        onBackground = backgroundContent,
        surface = background,
        onSurface = backgroundContent,
        surfaceVariant = soft,
        onSurfaceVariant = softContent,
        inverseSurface = strong,
        inverseOnSurface = strongContent,
        outline = mid,
        outlineVariant = soft,
        surfaceTint = strong,
        surfaceBright = soft,
        surfaceDim = background,
        surfaceContainer = soft,
        surfaceContainerHigh = soft,
        surfaceContainerHighest = soft,
        surfaceContainerLow = soft,
        surfaceContainerLowest = soft,
        primaryFixed = strong,
        primaryFixedDim = strong,
        onPrimaryFixed = strongContent,
        onPrimaryFixedVariant = strongContent,
        secondaryFixed = mid,
        secondaryFixedDim = mid,
        onSecondaryFixed = midContent,
        onSecondaryFixedVariant = midContent,
        tertiaryFixed = mid,
        tertiaryFixedDim = mid,
        onTertiaryFixed = midContent,
        onTertiaryFixedVariant = midContent,
    )
}

internal fun resolveColorScheme(
    palette: AppPalette,
    darkTheme: Boolean,
    context: Context?,
    sdkInt: Int,
): ColorScheme {
    if (palette == AppPalette.Dynamic && sdkInt >= Build.VERSION_CODES.S) {
        val dynamicContext = requireNotNull(context) {
            "A Context is required to resolve the Dynamic palette on Android 12+."
        }
        return if (darkTheme) {
            dynamicDarkColorScheme(dynamicContext)
        } else {
            dynamicLightColorScheme(dynamicContext)
        }
    }

    val resolvedPalette =
        if (palette == AppPalette.Dynamic) AppPalette.Blue else palette
    return paletteTokens(resolvedPalette, darkTheme).toColorScheme(darkTheme)
}
