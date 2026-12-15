package com.redmcid.pastelthemekit.theme

import androidx.compose.ui.graphics.Color

internal val RedLight = PaletteTokens(
    background = Color(0xFFFEEAEB),
    soft = Color(0xFFFF969A),
    mid = Color(0xFFFF7A7B),
    strong = Color(0xFFD7595A),
)

internal val GreenLight = PaletteTokens(
    background = Color(0xFFEAFDEA),
    soft = Color(0xFFADE6B0),
    mid = Color(0xFF73C67A),
    strong = Color(0xFF41AA50),
)

internal val BlueLight = PaletteTokens(
    background = Color(0xFFE6FFFF),
    soft = Color(0xFFC0DAFF),
    mid = Color(0xFF7FB3FF),
    strong = Color(0xFF4385F5),
)

internal val MonoLight = PaletteTokens(
    background = Color(0xFFF4F4F4),
    soft = Color(0xFFD4D4D4),
    mid = Color(0xFFAAAAAA),
    strong = Color(0xFF2E2E2E),
)

internal val RedDark = PaletteTokens(
    background = Color(0xFF1F1211),
    soft = Color(0xFF4C2A29),
    mid = Color(0xFF8A4847),
    strong = Color(0xFFE98481),
)

internal val GreenDark = PaletteTokens(
    background = Color(0xFF101910),
    soft = Color(0xFF213A23),
    mid = Color(0xFF35673A),
    strong = Color(0xFF66B26D),
)

internal val BlueDark = PaletteTokens(
    background = Color(0xFF101620),
    soft = Color(0xFF25344E),
    mid = Color(0xFF3E5C8F),
    strong = Color(0xFF73A2EF),
)

internal val MonoDark = PaletteTokens(
    background = Color(0xFF141414),
    soft = Color(0xFF333333),
    mid = Color(0xFF5B5B5B),
    strong = Color(0xFFE0E0E0),
)

internal fun paletteTokens(palette: AppPalette, darkTheme: Boolean): PaletteTokens =
    when (palette) {
        AppPalette.Blue, AppPalette.Dynamic ->
            if (darkTheme) BlueDark else BlueLight
        AppPalette.Red ->
            if (darkTheme) RedDark else RedLight
        AppPalette.Green ->
            if (darkTheme) GreenDark else GreenLight
        AppPalette.Monochrome ->
            if (darkTheme) MonoDark else MonoLight
    }
