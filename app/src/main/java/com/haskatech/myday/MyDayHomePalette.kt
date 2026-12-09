package com.haskatech.myday

import androidx.compose.ui.graphics.Color

/**
 * Theme-aware colours for the My Day Top 3 priority card.
 * The light and dark surfaces share the same muted emerald identity.
 */
object MyDayHomePalette {
    val LightTop3Background = Color(0xFFE5F0EB)
    val DarkTop3Background = Color(0xFF254D43)
    val LightTop3Foreground = Color(0xFF20483D)
    val DarkTop3Foreground = Color.White
    val LightTop3Accent = Color(0xFF356B58)
    val DarkTop3Accent = Color(0xFFB6E0CF)

    fun top3Background(isLightMode: Boolean) =
        if (isLightMode) LightTop3Background else DarkTop3Background

    fun top3Foreground(isLightMode: Boolean) =
        if (isLightMode) LightTop3Foreground else DarkTop3Foreground

    fun top3Accent(isLightMode: Boolean) =
        if (isLightMode) LightTop3Accent else DarkTop3Accent
}
