package com.hhuezo.pdfconverter.data

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.hhuezo.pdfconverter.R
import com.hhuezo.pdfconverter.ui.theme.BrandPalette

/**
 * Colores de marca seleccionables. El predeterminado al instalar es [Green].
 */
enum class AppAccentColor(
    val id: String,
    @StringRes val labelRes: Int,
) {
    Green("green", R.string.accent_green),
    Red("red", R.string.accent_red),
    Blue("blue", R.string.accent_blue),
    Teal("teal", R.string.accent_teal),
    Amber("amber", R.string.accent_amber),
    ;

    val palette: BrandPalette
        get() = when (this) {
            Green -> BrandPalettes.Green
            Red -> BrandPalettes.Red
            Blue -> BrandPalettes.Blue
            Teal -> BrandPalettes.Teal
            Amber -> BrandPalettes.Amber
        }

    /** Muestra en el selector de ajustes. */
    val swatch: Color
        get() = palette.primary

    companion object {
        val Default = Green

        fun fromId(id: String?): AppAccentColor =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: Default
    }
}

private object BrandPalettes {
    val Green = BrandPalette(
        primary = Color(0xFF0F5C56),
        primaryContainer = Color(0xFF1A7A72),
        onPrimaryContainer = Color(0xFFF4FFFC),
        primaryFixed = Color(0xFFD7EFEA),
        onPrimaryFixed = Color(0xFF04332F),
        primaryFixedDim = Color(0xFFB8DDD6),
        inversePrimary = Color(0xFF8FD4CC),
        heroStart = Color(0xEB1A7A72),
        heroEnd = Color(0xEB0A4A45),
        brandTint = Color(0x140F5C56),
        glassTint = Color(0xFFF4FFFC),
        orbSecondary = Color(0xFF14B8A6),
    )

    val Red = BrandPalette(
        primary = Color(0xFFA30000),
        primaryContainer = Color(0xFF870000),
        onPrimaryContainer = Color(0xFFFFF1F0),
        primaryFixed = Color(0xFFFDF1F1),
        onPrimaryFixed = Color(0xFF5C0000),
        primaryFixedDim = Color(0xFFF5D0D0),
        inversePrimary = Color(0xFFFFB4AB),
        heroStart = Color(0xEBAF0E0E),
        heroEnd = Color(0xEB820000),
        brandTint = Color(0x14A30000),
        glassTint = Color(0xFFFFF8F8),
        orbSecondary = Color(0xFFDC2626),
    )

    val Blue = BrandPalette(
        primary = Color(0xFF1D4ED8),
        primaryContainer = Color(0xFF1E40AF),
        onPrimaryContainer = Color(0xFFEEF2FF),
        primaryFixed = Color(0xFFE0E7FF),
        onPrimaryFixed = Color(0xFF1E3A8A),
        primaryFixedDim = Color(0xFFC7D2FE),
        inversePrimary = Color(0xFF93C5FD),
        heroStart = Color(0xEB2563EB),
        heroEnd = Color(0xEB1E3A8A),
        brandTint = Color(0x141D4ED8),
        glassTint = Color(0xFFF5F8FF),
        orbSecondary = Color(0xFF3B82F6),
    )

    val Teal = BrandPalette(
        primary = Color(0xFF0E7490),
        primaryContainer = Color(0xFF155E75),
        onPrimaryContainer = Color(0xFFECFEFF),
        primaryFixed = Color(0xFFCFFAFE),
        onPrimaryFixed = Color(0xFF164E63),
        primaryFixedDim = Color(0xFFA5F3FC),
        inversePrimary = Color(0xFF67E8F9),
        heroStart = Color(0xEB0891B2),
        heroEnd = Color(0xEB155E75),
        brandTint = Color(0x140E7490),
        glassTint = Color(0xFFF0FDFF),
        orbSecondary = Color(0xFF22D3EE),
    )

    val Amber = BrandPalette(
        primary = Color(0xFFB45309),
        primaryContainer = Color(0xFF92400E),
        onPrimaryContainer = Color(0xFFFFFBEB),
        primaryFixed = Color(0xFFFEF3C7),
        onPrimaryFixed = Color(0xFF78350F),
        primaryFixedDim = Color(0xFFFDE68A),
        inversePrimary = Color(0xFFFBBF24),
        heroStart = Color(0xEBD97706),
        heroEnd = Color(0xEB92400E),
        brandTint = Color(0x14B45309),
        glassTint = Color(0xFFFFFBF5),
        orbSecondary = Color(0xFFF59E0B),
    )
}
