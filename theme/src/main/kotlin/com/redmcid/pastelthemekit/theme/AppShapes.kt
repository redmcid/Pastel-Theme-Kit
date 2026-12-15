package com.redmcid.pastelthemekit.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Reusable corner shapes for the theme's controls and surfaces. */
public object AppShapes {
    /** Capsule shape for controls, chips, navigation, and mini players. */
    public val Pill: RoundedCornerShape = RoundedCornerShape(50)

    /** Rounded shape for cards, album art, and sheets. */
    public val Large: RoundedCornerShape = RoundedCornerShape(28.dp)

    /** Compact rounded shape for small elements. */
    public val Small: RoundedCornerShape = RoundedCornerShape(12.dp)
}

internal val AppMaterialShapes = Shapes(
    extraSmall = AppShapes.Small,
    small = AppShapes.Small,
    medium = AppShapes.Large,
    large = AppShapes.Large,
    extraLarge = AppShapes.Large,
)
