package com.laddugopal.gosala.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

object GosalaPalette {
    val Forest = Color(0xFF174C37)
    val ForestDark = Color(0xFF103829)
    val Sage = Color(0xFFEAF1E8)
    val SageStrong = Color(0xFFD8E6D5)
    val Cream = Color(0xFFF7F4EC)
    val Saffron = Color(0xFFEAAE45)
    val WarmWhite = Color(0xFFFFFEFA)
    val Ink = Color(0xFF1E2A24)
    val Muted = Color(0xFF738078)
}

private val GosalaColors = lightColorScheme(
    primary = GosalaPalette.Forest,
    onPrimary = Color.White,
    primaryContainer = GosalaPalette.Sage,
    onPrimaryContainer = GosalaPalette.ForestDark,
    secondary = GosalaPalette.Saffron,
    onSecondary = GosalaPalette.ForestDark,
    tertiary = GosalaPalette.SageStrong,
    background = GosalaPalette.Cream,
    onBackground = GosalaPalette.Ink,
    surface = GosalaPalette.WarmWhite,
    onSurface = GosalaPalette.Ink,
    surfaceVariant = Color(0xFFF1EEE5),
    outline = Color(0xFFDCE2DA),
    error = Color(0xFFB54737)
)

val GosalaTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = 40.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 21.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    )
)

@Composable
fun GosalaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GosalaColors,
        typography = GosalaTypography,
        content = content
    )
}
