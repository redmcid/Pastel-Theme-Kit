package com.redmcid.pastelthemekit.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

/** Available fixed palettes and Android's wallpaper-derived Dynamic palette. */
public enum class AppPalette {
    /** Blue pastel palette. */
    Blue,

    /** Red pastel palette. */
    Red,

    /** Green pastel palette. */
    Green,

    /** Monochrome palette. */
    Monochrome,

    /** Android wallpaper-derived colors on Android 12+, otherwise Blue. */
    Dynamic,
}

/** Defaults and platform capability information for [AppTheme]. */
public object AppThemeDefaults {
    /** True on Android 12+ (API 31+); hide the Dynamic option when false. */
    public val isDynamicSupported: Boolean
        get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
}

/**
 * Applies this library's Material 3 color scheme and shapes to [content].
 *
 * @param palette Palette to apply.
 * @param darkTheme Whether to use the dark palette variant.
 * @param content The themed UI.
 */
@Composable
public fun AppTheme(
    palette: AppPalette = AppPalette.Blue,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
): Unit {
    val context = LocalContext.current
    val colorScheme = remember(palette, darkTheme, context) {
        resolveColorScheme(palette, darkTheme, context, Build.VERSION.SDK_INT)
    }
    MaterialTheme(
        colorScheme = colorScheme,
        shapes = AppMaterialShapes,
        content = content,
    )
}
