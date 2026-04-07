package co.gul.opener.ui.theme

import androidx.compose.ui.graphics.Color

// --- Brand palette ------------------------------------------------------

// Opener uses a deep-space teal/indigo brand with neon-pulse accents.

val OpenerTeal10 = Color(0xFF001F24)
val OpenerTeal20 = Color(0xFF003640)
val OpenerTeal30 = Color(0xFF004E5C)
val OpenerTeal40 = Color(0xFF006779)
val OpenerTeal80 = Color(0xFF4DD9F2)
val OpenerTeal90 = Color(0xFFABEEFF)
val OpenerTeal95 = Color(0xFFD4F6FF)
val OpenerTeal99 = Color(0xFFF2FDFF)

val OpenerIndigo10 = Color(0xFF0F0050)
val OpenerIndigo20 = Color(0xFF210079)
val OpenerIndigo30 = Color(0xFF3500A8)
val OpenerIndigo40 = Color(0xFF4B1FD1)
val OpenerIndigo80 = Color(0xFFBEB2FF)
val OpenerIndigo90 = Color(0xFFE3DFFF)
val OpenerIndigo99 = Color(0xFFFFFBFF)

val OpenerCoral10 = Color(0xFF3B0006)
val OpenerCoral20 = Color(0xFF60000D)
val OpenerCoral30 = Color(0xFF8B1320)
val OpenerCoral40 = Color(0xFFB02A34)
val OpenerCoral80 = Color(0xFFFFB3B3)
val OpenerCoral90 = Color(0xFFFFDAD9)

val NeonPulse = Color(0xFF00FFCC)   // active discovery glow
val NeonPulseAlpha30 = Color(0x4D00FFCC)

val Neutral10 = Color(0xFF191C1D)
val Neutral20 = Color(0xFF2D3132)
val Neutral50 = Color(0xFF707778)
val Neutral80 = Color(0xFFC0C8CA)
val Neutral90 = Color(0xFFDCE4E6)
val Neutral95 = Color(0xFFEAF2F4)
val Neutral99 = Color(0xFFF5FAFB)

val NeutralVariant20 = Color(0xFF252D2E)
val NeutralVariant30 = Color(0xFF3B4345)
val NeutralVariant50 = Color(0xFF5F6869)
val NeutralVariant60 = Color(0xFF788587)
val NeutralVariant80 = Color(0xFFB8C5C8)
val NeutralVariant90 = Color(0xFFD4E1E4)

// --- Avatar palette -----------------------------------------------------------------
val AvatarColors = listOf(
    Color(0xFF1A73E8),
    Color(0xFF00BCD4),
    Color(0xFF4CAF50),
    Color(0xFFFF5722),
    Color(0xFF9C27B0),
    Color(0xFFFF9800),
    Color(0xFF795548),
    Color(0xFF607D8B),
    Color(0xFFE91E63),
    Color(0xFF009688)
)

fun avatarColorFor(seed: String): Color =
    AvatarColors[(seed.hashCode().and(0x7FFFFFFF)) % AvatarColors.size]