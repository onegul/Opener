package co.gul.opener.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext


// --- Primary experience ---------------------------
val DarkColorScheme = darkColorScheme(
    primary = OpenerTeal80,
    onPrimary = OpenerTeal20,
    primaryContainer = OpenerTeal30,
    onPrimaryContainer = OpenerTeal90,
    secondary = OpenerIndigo80,
    onSecondary = OpenerIndigo20,
    secondaryContainer = OpenerIndigo30,
    onSecondaryContainer = OpenerIndigo90,
    tertiary = NeonPulse,
    onTertiary = Neutral10,
    tertiaryContainer = OpenerTeal20,
    onTertiaryContainer = OpenerTeal90,
    error = OpenerCoral80,
    onError = OpenerCoral20,
    errorContainer = OpenerCoral30,
    onErrorContainer = OpenerCoral90,
    background = Neutral10,
    onBackground = Neutral90,
    surface = Neutral10,
    onSurface = Neutral90,
    surfaceVariant = NeutralVariant30,
    onSurfaceVariant = NeutralVariant80,
    outline = NeutralVariant60,
    outlineVariant = NeutralVariant30,
    inverseSurface = Neutral90,
    inverseOnSurface = Neutral20,
    inversePrimary = OpenerTeal40,
)

val LightColorScheme = lightColorScheme(
    primary = OpenerTeal40,
    onPrimary = Color.White,
    primaryContainer = OpenerTeal90,
    onPrimaryContainer = OpenerTeal10,
    secondary = OpenerIndigo40,
    onSecondary = Color.White,
    secondaryContainer = OpenerIndigo90,
    onSecondaryContainer = OpenerIndigo10,
    tertiary = OpenerTeal30,
    onTertiary = Color.White,
    tertiaryContainer = OpenerTeal95,
    onTertiaryContainer = OpenerTeal10,
    error = OpenerCoral40,
    onError = Color.White,
    errorContainer = OpenerCoral90,
    onErrorContainer = OpenerCoral10,
    background = Neutral99,
    onBackground = Neutral10,
    surface = Neutral99,
    onSurface = Neutral10,
    surfaceVariant = NeutralVariant90,
    onSurfaceVariant = NeutralVariant30,
    outline = NeutralVariant50,
    outlineVariant = NeutralVariant80,
    inverseSurface = Neutral20,
    inverseOnSurface = Neutral95,
    inversePrimary = OpenerTeal80,
)

@Composable
fun OpenerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Extra brand tokens (e.g., the neon discovery glow) provided via CompositionLocal
    val extendedColors = if (darkTheme) darkExtendedColors else lightExtendedColors
    CompositionLocalProvider(LocalOpenerColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = OpenerTypography,
            content = content
        )
    }
}


// --- Extended brand tokens ---------------------------------------

@Immutable
data class OpenerExtendedColors(
    val discoveryGlow: Color,
    val discoveryGlowAlpha: Color,
    val chatBubbleOut: Color,
    val chatBubbleIn: Color,
    val onChatBubbleOut: Color,
    val onChatBubbleIn: Color
)

val darkExtendedColors = OpenerExtendedColors(
    discoveryGlow = NeonPulse,
    discoveryGlowAlpha = NeonPulseAlpha30,
    chatBubbleOut = OpenerTeal30,
    chatBubbleIn = NeutralVariant30,
    onChatBubbleOut = OpenerTeal90,
    onChatBubbleIn = NeutralVariant90
)

val lightExtendedColors = OpenerExtendedColors(
    discoveryGlow = OpenerTeal40,
    discoveryGlowAlpha = NeonPulseAlpha30,
    chatBubbleOut = OpenerTeal90,
    chatBubbleIn = NeutralVariant90,
    onChatBubbleOut = OpenerTeal10,
    onChatBubbleIn = Neutral10
)

val LocalOpenerColors = staticCompositionLocalOf { darkExtendedColors }

/**
 * Convenience accessor
 */
object OpenerTheme {
    val extendedColors: OpenerExtendedColors
        @Composable get() = LocalOpenerColors.current
}