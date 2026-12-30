package com.naveen.nexusai.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.naveen.nexusai.data.prefs.ThemeMode

/**
 * Brand colours that Material's scheme has no slot for.
 * Every component reads accents through [NexusTheme.extended] so dark and light share one code path.
 */
@Immutable
data class ExtendedColors(
    val dark: Boolean,
    /** Primary accent: deep purple (violet-600) on light surfaces, soft violet on dark. */
    val accent: Color,
    /** Deeper partner of [accent] for gradients. */
    val accentAlt: Color,
    /** Tinted fill for chips / selected states. */
    val accentSoft: Color,
    val emerald: Color,
    val amber: Color,
    val rose: Color,
    /** Glass card fill (alpha is applied by then component). */
    val glass: Color,
    val glassAlt: Color,
    val glassBorder: Color,
    val glassHighlight: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    /** Orb particles: A = back/deep, B = front/light. */
    val particleA: Color,
    val particleB: Color,
    /** Background radial glows. */
    val glowA: Color,
    val glowB: Color,
    val gradientButtonStart: Color,
    val gradientButtonEnd: Color,
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        dark = false,
        accent = CyanDeep,
        accentAlt = VioletDeep,
        accentSoft = Color(0xFFE8F1FF),
        emerald = EmeraldDeep,
        amber = AmberDeep,
        rose = RoseDeep,
        glass = Color.White,
        glassAlt = LightSurfaceAlt,
        glassBorder = Color(0x1F1F5FD6),
        glassHighlight = Color(0x99FFFFFF),
        textPrimary = TextPrimaryLight,
        textSecondary = TextSecondaryLight,
        particleA = ParticleVioletLight,
        particleB = ParticleBlueLight,
        glowA = GlowLavender,
        glowB = GlowSkyLight,
        gradientButtonStart = VioletDeep,
        gradientButtonEnd = BlueDeep,
    )
}

/** `NexusTheme.extended.accent` anywhere inside the theme. */
object NexusTheme {
    val extended: ExtendedColors
        @Composable @ReadOnlyComposable get() = LocalExtendedColors.current
}

/** Pre-built palettes – swapped by [NexusTheme] depending on the theme mode. */
private val ExtendedLight = ExtendedColors(
    dark = false,
    accent = CyanDeep,             // violet-600
    accentAlt = VioletDeep,        // violet-700
    accentSoft = Color(0xFFE8F1FF),
    emerald = EmeraldDeep,
    amber = AmberDeep,
    rose = RoseDeep,
    glass = Color.White,
    glassAlt = LightSurfaceAlt,
    glassBorder = Color(0x1F1F5FD6),
    glassHighlight = Color(0x99FFFFFF),
    textPrimary = TextPrimaryLight,
    textSecondary = TextSecondaryLight,
    particleA = ParticleVioletLight,
    particleB = ParticleBlueLight,
    glowA = GlowLavender,
    glowB = GlowSkyLight,
    gradientButtonStart = VioletDeep,
    gradientButtonEnd = BlueDeep,
)

private val ExtendedDark = ExtendedColors(
    dark = true,
    accent = ElectricCyan,         // soft violet for dark surfaces
    accentAlt = DeepViolet,
    accentSoft = Color(0xFF14294D),
    emerald = Emerald,
    amber = Amber,
    rose = Rose,
    glass = Color(0xFF101828),
    glassAlt = ObsidianElevated,
    glassBorder = Color(0xFF243352),
    glassHighlight = Color(0x33FFFFFF),
    textPrimary = TextPrimaryDark,
    textSecondary = TextSecondaryDark,
    particleA = ParticleVioletDark,
    particleB = ParticleCyanDark,
    glowA = DeepViolet,
    glowB = VioletSoft,
    gradientButtonStart = DeepViolet,
    gradientButtonEnd = VioletSoft,
)

private val LightScheme = lightColorScheme(
    primary = VioletDeep,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE3ECFA),
    onPrimaryContainer = Color(0xFF0B2E73),
    secondary = BlueDeep,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE0F4FA),
    onSecondaryContainer = Color(0xFF075E78),
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceAlt,
    onSurfaceVariant = TextSecondaryLight,
    outline = OutlineLight,
    outlineVariant = Color(0xFFE9EEF7),
    error = RoseDeep,
)

private val DarkScheme = darkColorScheme(
    primary = VioletSoft,
    onPrimary = Color(0xFF06122B),
    primaryContainer = Color(0xFF173A75),
    onPrimaryContainer = Color(0xFFD9E8FF),
    secondary = ElectricCyan,
    onSecondary = Color(0xFF06122B),
    secondaryContainer = Color(0xFF14294D),
    onSecondaryContainer = Color(0xFFC3E4F5),
    surface = Color(0xFF101828),
    surfaceVariant = ObsidianElevated,
    onSurface = TextPrimaryDark,
    onSurfaceVariant = TextSecondaryDark,
    background = Obsidian,
    onBackground = TextPrimaryDark,
    outline = OutlineDark,
    error = Rose,
)

@Composable
fun NexusTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    content: @Composable () -> Unit,
) {
    val dark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val extended = if (dark) ExtendedDark else ExtendedLight
    val scheme = if (dark) DarkScheme else LightScheme
    CompositionLocalProvider(LocalExtendedColors provides extended) {
        MaterialTheme(colorScheme = scheme, typography = NexusTypography, shapes = NexusShapes) {
            content()
        }
    }
}
