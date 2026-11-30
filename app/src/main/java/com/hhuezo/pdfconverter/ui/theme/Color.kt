package com.hhuezo.pdfconverter.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.hhuezo.pdfconverter.data.AppAccentColor

/**
 * Paleta de marca dinámica (cambia con el acento elegido en Ajustes).
 */
data class BrandPalette(
    val primary: Color,
    val primaryContainer: Color,
    val onPrimary: Color = Color.White,
    val onPrimaryContainer: Color,
    val primaryFixed: Color,
    val onPrimaryFixed: Color,
    val primaryFixedDim: Color,
    val inversePrimary: Color,
    val heroStart: Color,
    val heroEnd: Color,
    val brandTint: Color,
    val glassTint: Color,
    val orbSecondary: Color,
) {
    val pdfAccent: Color get() = primary
    val pdfAccentContainer: Color get() = primaryFixed
}

val LocalBrandColors = staticCompositionLocalOf {
    AppAccentColor.Default.palette
}

/** Acceso Compose a la paleta activa. */
object BrandColors {
    val primary: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.primary
    val primaryContainer: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.primaryContainer
    val onPrimary: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.onPrimary
    val onPrimaryContainer: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.onPrimaryContainer
    val primaryFixed: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.primaryFixed
    val pdfAccent: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.pdfAccent
    val pdfAccentContainer: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.pdfAccentContainer
    val heroStart: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.heroStart
    val heroEnd: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.heroEnd
    val brandTint: Color
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current.brandTint
}

// Fallback estático = verde (instalación por defecto / previews / status bar inicial)
private val DefaultBrand = AppAccentColor.Default.palette

@Deprecated("Usa BrandColors.primary o MaterialTheme.colorScheme.primary", ReplaceWith("BrandColors.primary"))
val Primary = DefaultBrand.primary

@Deprecated("Usa BrandColors.primaryContainer", ReplaceWith("BrandColors.primaryContainer"))
val PrimaryContainer = DefaultBrand.primaryContainer

val OnPrimary = DefaultBrand.onPrimary
val OnPrimaryContainer = DefaultBrand.onPrimaryContainer
val PrimaryFixed = DefaultBrand.primaryFixed
val OnPrimaryFixed = DefaultBrand.onPrimaryFixed
val PrimaryFixedDim = DefaultBrand.primaryFixedDim
val InversePrimary = DefaultBrand.inversePrimary
val PdfAccent = DefaultBrand.pdfAccent
val PdfAccentContainer = DefaultBrand.pdfAccentContainer
val StudioHeroStart = DefaultBrand.heroStart
val StudioHeroEnd = DefaultBrand.heroEnd
val BrandTint = DefaultBrand.brandTint

// Secondary — stone (neutros compartidos)
val Secondary = Color(0xFF57534E)
val SecondaryContainer = Color(0xFFE7E5E4)
val OnSecondary = Color(0xFFFFFFFF)
val OnSecondaryContainer = Color(0xFF44403C)
val SecondaryFixed = Color(0xFFE7E5E4)
val OnSecondaryFixed = Color(0xFF1C1917)
val SecondaryFixedDim = Color(0xFFD6D3D1)

// Tertiary
val Tertiary = Color(0xFF78716C)
val TertiaryContainer = Color(0xFFE7E5E4)
val OnTertiary = Color(0xFFFFFFFF)
val OnTertiaryContainer = Color(0xFF292524)
val TertiaryFixed = Color(0xFFE7E5E4)
val OnTertiaryFixed = Color(0xFF1C1917)
val TertiaryFixedDim = Color(0xFFD6D3D1)

// Surface / Background
val Background = Color(0xFFF3F3F6)
val OnBackground = Color(0xFF1C1917)
val Surface = Color(0xFFF3F3F6)
val OnSurface = Color(0xFF1C1917)
val SurfaceVariant = Color(0xFFE7E5E4)
val OnSurfaceVariant = Color(0xFF57534E)
val SurfaceContainer = Color(0xFFF0EFED)
val SurfaceContainerLow = Color(0xFFF5F5F4)
val SurfaceContainerHigh = Color(0xFFE7E5E4)
val SurfaceContainerHighest = Color(0xFFD6D3D1)
val SurfaceContainerLowest = Color(0xFFFFFFFF)
val SurfaceDim = Color(0xFFD6D3D1)
val SurfaceBright = Color(0xFFFBFBFA)

// Outline / Error
val Outline = Color(0xFFA8A29E)
val OutlineVariant = Color(0xFFD6D3D1)
val Error = Color(0xFFBA1A1A)
val OnError = Color(0xFFFFFFFF)
val ErrorContainer = Color(0xFFFFDAD6)
val OnErrorContainer = Color(0xFF93000A)

// Inverse
val InverseSurface = Color(0xFF292524)
val InverseOnSurface = Color(0xFFF5F5F4)

// Studio glass helpers
val StudioGlass = Color(0xADFFFFFF)
val StudioGlassBorder = Color(0xD9FFFFFF)
