package com.redmcid.pastelthemekit.theme

import androidx.compose.ui.graphics.Color
import kotlin.math.max
import kotlin.math.min

private val Ink = Color(0xFF141414)

internal fun contrast(first: Color, second: Color): Double {
    val firstLuminance = relativeLuminance(first)
    val secondLuminance = relativeLuminance(second)
    return (max(firstLuminance, secondLuminance) + 0.05) /
        (min(firstLuminance, secondLuminance) + 0.05)
}

internal fun contentColorFor(color: Color): Color =
    if (contrast(color, Ink) >= contrast(color, Color.White)) Ink else Color.White

private fun relativeLuminance(color: Color): Double {
    fun linearize(channel: Float): Double {
        val normalized = channel.toDouble()
        return if (normalized <= 0.04045) {
            normalized / 12.92
        } else {
            Math.pow((normalized + 0.055) / 1.055, 2.4)
        }
    }

    return 0.2126 * linearize(color.red) +
        0.7152 * linearize(color.green) +
        0.0722 * linearize(color.blue)
}
