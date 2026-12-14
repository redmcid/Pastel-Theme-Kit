# GitHub Copilot Instructions — Pastel-Theme-Kit (Material 3 for Jetpack Compose)

> Project name: **Pastel-Theme-Kit**. Do NOT use "Material You" in the repo or artifact name (it is a Google trademark).

## 1. Project Overview
A small, reusable **Kotlin + Jetpack Compose** library that gives any Android app the same Material 3 look:
5 selectable palettes (4 fixed pastel/mono palettes + Dynamic color), light and dark variants, pill/capsule shapes, and later a few shared components.

- Target consumer: any Android app (API 26+) that adds this library as one dependency and calls one `AppTheme { }`.
- Free & Open Source, local-first, **no network code, no INTERNET permission, no analytics, no non-FOSS dependencies**.

## 2. Strict Technical Rules
1. 100% Kotlin. 100% Jetpack Compose. No XML layouts.
2. `minSdk = 26`, `compileSdk = 35`, `targetSdk = 35`, JDK 17.
3. Dynamic color (`dynamicLightColorScheme` / `dynamicDarkColorScheme`) may ONLY be called inside `if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)`. On API 26–30 it must silently fall back to **Pastel Blue**. Never show a Toast, never log an error, never crash.
4. Allowed dependencies: Compose BOM, `material3`, `androidx.core:core-ktx`. Later (v0.2+): `androidx.graphics:graphics-shapes`. Nothing else without asking.
5. Some Material 3 Expressive APIs are experimental and may change. Prefer stable APIs. If an experimental API is used, annotate with the proper `@OptIn`, isolate it in one file, and pin the library version.
6. Public API uses Kotlin **explicit API mode** and has **KDoc**. Internal helpers are `internal`.
7. Never hardcode colors, dp or shapes inside composables. Always read from the theme tokens.
8. Do not invent APIs. If unsure that a function exists in the pinned library version, say so instead of guessing.

## 3. Repository Layout
```
:theme        # v0.1  palettes, AppTheme, shapes tokens
:demo         # v0.1  sample app showing all palettes x light/dark
:components   # v0.2+ pill button, seekbar/slider, chips, switch
              # v0.3+ pill bottom navigation, mini-player capsule
```
Only build what the current version needs. Do not scaffold empty future modules.

## 4. Public API (v0.1)
```kotlin
public enum class AppPalette { Blue, Red, Green, Monochrome, Dynamic }

@Composable
public fun AppTheme(
    palette: AppPalette = AppPalette.Blue,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
)

public object AppThemeDefaults {
    /** True on Android 12+ (API 31+). Apps should hide the Dynamic option when false. */
    public val isDynamicSupported: Boolean
        get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
}

public object AppShapes {
    public val Pill = RoundedCornerShape(50)   // controls: buttons, chips, nav, mini player
    public val Large = RoundedCornerShape(28.dp) // cards, album art, sheets
    public val Small = RoundedCornerShape(12.dp) // small elements
}
```
Use exactly **three** corner sizes everywhere: Pill, 28 dp, 12 dp. Map them into `MaterialTheme.shapes` (small = 12 dp, medium and large = 28 dp, extraLarge = 28 dp).

## 5. Color Tokens (single source of truth)
All fixed palettes are defined ONCE in `Palettes.kt` using this type. Everything else is derived from it, so palettes stay in sync.

```kotlin
internal data class PaletteTokens(
    val background: Color, // app background
    val soft: Color,       // subtle fill / containers
    val mid: Color,        // medium fill / secondary
    val strong: Color,     // main accent / primary
)
```

### Light
| Palette | background | soft | mid | strong |
|---|---|---|---|---|
| Red | `#FEEAEB` | `#FF969A` | `#FF7A7B` | `#D7595A` |
| Green | `#EAFDEA` | `#ADE6B0` | `#73C67A` | `#41AA50` |
| Blue | `#E6FFFF` | `#C0DAFF` | `#7FB3FF` | `#4385F5` |
| Monochrome | `#F4F4F4` | `#D4D4D4` | `#AAAAAA` | `#2E2E2E` |

### Dark
| Palette | background | soft | mid | strong |
|---|---|---|---|---|
| Red | `#1F1211` | `#4C2A29` | `#8A4847` | `#E98481` |
| Green | `#101910` | `#213A23` | `#35673A` | `#66B26D` |
| Blue | `#101620` | `#25344E` | `#3E5C8F` | `#73A2EF` |
| Monochrome | `#141414` | `#333333` | `#5B5B5B` | `#E0E0E0` |

Kotlin form (write as `Color(0xFF......)`):
```kotlin
internal val RedLight   = PaletteTokens(Color(0xFFFEEAEB), Color(0xFFFF969A), Color(0xFFFF7A7B), Color(0xFFD7595A))
internal val GreenLight = PaletteTokens(Color(0xFFEAFDEA), Color(0xFFADE6B0), Color(0xFF73C67A), Color(0xFF41AA50))
internal val BlueLight  = PaletteTokens(Color(0xFFE6FFFF), Color(0xFFC0DAFF), Color(0xFF7FB3FF), Color(0xFF4385F5))
internal val MonoLight  = PaletteTokens(Color(0xFFF4F4F4), Color(0xFFD4D4D4), Color(0xFFAAAAAA), Color(0xFF2E2E2E))

internal val RedDark    = PaletteTokens(Color(0xFF1F1211), Color(0xFF4C2A29), Color(0xFF8A4847), Color(0xFFE98481))
internal val GreenDark  = PaletteTokens(Color(0xFF101910), Color(0xFF213A23), Color(0xFF35673A), Color(0xFF66B26D))
internal val BlueDark   = PaletteTokens(Color(0xFF101620), Color(0xFF25344E), Color(0xFF3E5C8F), Color(0xFF73A2EF))
internal val MonoDark   = PaletteTokens(Color(0xFF141414), Color(0xFF333333), Color(0xFF5B5B5B), Color(0xFFE0E0E0))
```
Do not change these values without being asked.

## 6. Token → Material `ColorScheme` Mapping
Build the scheme with `lightColorScheme(...)` / `darkColorScheme(...)` from ONE function, e.g. `PaletteTokens.toColorScheme(dark: Boolean)`:

| Material role | Token |
|---|---|
| `background`, `surface` | `background` |
| `surfaceVariant`, `surfaceContainer*` | `soft` |
| `primary` | `strong` |
| `primaryContainer` | `soft` |
| `secondary`, `tertiary` | `mid` |
| `secondaryContainer`, `tertiaryContainer` | `soft` |
| `outline` | `mid` |
| `outlineVariant` | `soft` |
| `onBackground`, `onSurface` | `contentColorFor(background)` |
| every other `onX` | `contentColorFor(X)` |

Leave the `error*` roles at Material defaults.

### Text/icon color rule (important)
Do NOT hardcode "white on primary". Pick whichever of **white (`#FFFFFF`)** or **ink (`#141414`)** has the higher contrast:
```kotlin
internal fun contentColorFor(color: Color): Color =
    if (contrast(color, Ink) >= contrast(color, Color.White)) Ink else Color.White
```
(WCAG relative luminance: `(L1 + 0.05) / (L2 + 0.05)`.) With the colors above this yields dark ink on Red/Green/Blue `strong` in light mode, white on Monochrome `strong` in light mode, and dark ink on every `strong` in dark mode. Every pair is ≥ 4.5:1 (worst is 4.8:1).

### Dynamic
- API 31+: `dynamicLightColorScheme(context)` / `dynamicDarkColorScheme(context)`.
- API 26–30: use `BlueLight` / `BlueDark`.

## Performance Rules
A theme library runs on every screen, so keep it cheap, especially for Android 8 devices.
1. Mark `PaletteTokens` as `@Immutable` so Compose can skip recomposition.
2. In `AppTheme`, build the `ColorScheme` inside `remember(palette, darkTheme, context)`. Never rebuild it on every recomposition.
3. Compute every `onX` color (the contrast check) once, while building the scheme. Never call `contentColorFor` from inside a composable that can recompose often.
4. Palettes, shapes and tokens are top-level `val`s or objects. Do not allocate shapes, colors or lists inside composables.
5. Create the Dynamic scheme once, inside the same `remember`.
6. For components (v0.2+): read animated values in the draw or layout phase (`graphicsLayer { }`, `drawBehind { }`), not in composition, so a progress bar does not recompose every frame. Use `derivedStateOf` for values that only matter when they cross a threshold. Avoid `Modifier.composed`.
7. No blur, `RenderEffect` or shader work in this library.
8. Do not optimize by guessing. Measure first (Layout Inspector recomposition counts, Macrobenchmark in the consuming app) and only then change code.

## 7. Tests & CI
- Unit tests (no emulator) in `:theme`:
  1. For every palette × light/dark × {`soft`, `mid`, `strong`, `background`}, `contrast(contentColorFor(c), c) >= 4.5`.
  2. `AppTheme(Dynamic)` on API < 31 resolves to the Blue scheme (test the resolver function, not the composable).
  3. Token ordering: contrast against `background` increases soft < mid < strong in both modes (Monochrome light is allowed to be much higher for `strong`).
  If a test fails, **report it, do not silently change the colors**.
- GitHub Actions on push/PR: JDK 17, Android SDK platform 35 + build-tools 35.0.0, `gradle/actions/setup-gradle` with `gradle-version: '8.9'`. The repo has no Gradle wrapper, so call `gradle` (not `./gradlew`): `gradle :theme:testDebugUnitTest :theme:lintDebug assembleDebug`. Upload the demo APK as an artifact.
- Later (optional): an emulator matrix (API 26, 30, 34) that takes screenshots of the demo app and uploads them as artifacts.

## 8. Demo App (`:demo`)
One screen: a row of 5 palette chips (Dynamic is hidden/disabled when `!isDynamicSupported`), a Light/Dark/System switch, and a preview card using `primary`, `primaryContainer`, `secondary`, `outline`, a pill button and a pill-shaped progress bar. This screen is what README screenshots come from.

## 9. Publishing
- Use `maven-publish` with a `release` publication (with sources jar) so the library can be consumed through JitPack: `com.github.<owner>:<repo>:<version>`. Verify the JitPack build actually succeeds before documenting it in the README.
- SemVer. Tags are exactly `vMAJOR.MINOR.PATCH` (e.g. `v0.1.0`). No suffixes such as `-final`, `-release`, `-build`.
- Keep `CHANGELOG.md` updated for every release.

## 10. README Rules
- Short and factual: what it is, requirements (API 26+, Kotlin, Compose), install, a 5-line usage example, the palette preview image, known limitations, license.
- Do NOT claim "first", "best" or "fastest". Describe only what exists.
- License: MIT (keep the existing `LICENSE` file; do not change it).

## 11. Code Style
- Small files, one responsibility each (`Palettes.kt`, `ColorSchemes.kt`, `AppTheme.kt`, `AppShapes.kt`, `Contrast.kt`).
- No `TODO` placeholders or dead code in commits.
- No emojis in code or comments. Comments explain *why*, not *what*.
- Prefer immutable data and pure functions for anything that can be unit tested.

## 12. Out of Scope
Blur or glass effects, network access, accounts, analytics, ads, and any proprietary (closed-source) dependency. Every dependency must be open source.
