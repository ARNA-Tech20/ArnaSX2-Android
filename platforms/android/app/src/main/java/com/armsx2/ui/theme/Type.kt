package com.armsx2.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val ArmsTypography = Typography(
    displayLarge = TextStyle(
        fontSize = 36.sp,
        lineHeight = 43.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.6).sp,
    ),
    headlineLarge = TextStyle(
        fontSize = 30.sp,
        lineHeight = 37.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.35).sp,
    ),
    headlineMedium = TextStyle(
        fontSize = 24.sp,
        lineHeight = 31.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    headlineSmall = TextStyle(
        fontSize = 20.sp,
        lineHeight = 27.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    titleLarge = TextStyle(
        fontSize = 19.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 23.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    titleSmall = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Medium,
    ),
    bodyLarge = TextStyle(
        fontSize = 17.sp,
        lineHeight = 25.sp,
        fontWeight = FontWeight.Normal,
    ),
    bodyMedium = TextStyle(
        fontSize = 15.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal,
    ),
    bodySmall = TextStyle(
        fontSize = 13.sp,
        lineHeight = 19.sp,
        fontWeight = FontWeight.Normal,
    ),
    labelLarge = TextStyle(
        fontSize = 15.sp,
        lineHeight = 21.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    labelMedium = TextStyle(
        fontSize = 13.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    labelSmall = TextStyle(
        fontSize = 12.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.Medium,
    ),
)


/** ArnaSX2: Lexend (SIL OFL 1.1) for the whole app, the same face the PC version uses. */
val Lexend = FontFamily(
    Font(com.armsx2.R.font.lexend_regular, FontWeight.Normal),
    Font(com.armsx2.R.font.lexend_medium, FontWeight.Medium),
    Font(com.armsx2.R.font.lexend_semibold, FontWeight.SemiBold),
    Font(com.armsx2.R.font.lexend_bold, FontWeight.Bold),
    Font(com.armsx2.R.font.lexend_bold, FontWeight.Black),
)

val ArnaTypography: Typography = ArmsTypography.run {
    Typography(
        displayLarge = displayLarge.copy(fontFamily = Lexend),
        displayMedium = displayMedium.copy(fontFamily = Lexend),
        displaySmall = displaySmall.copy(fontFamily = Lexend),
        headlineLarge = headlineLarge.copy(fontFamily = Lexend),
        headlineMedium = headlineMedium.copy(fontFamily = Lexend),
        headlineSmall = headlineSmall.copy(fontFamily = Lexend),
        titleLarge = titleLarge.copy(fontFamily = Lexend),
        titleMedium = titleMedium.copy(fontFamily = Lexend),
        titleSmall = titleSmall.copy(fontFamily = Lexend),
        bodyLarge = bodyLarge.copy(fontFamily = Lexend),
        bodyMedium = bodyMedium.copy(fontFamily = Lexend),
        bodySmall = bodySmall.copy(fontFamily = Lexend),
        labelLarge = labelLarge.copy(fontFamily = Lexend),
        labelMedium = labelMedium.copy(fontFamily = Lexend),
        labelSmall = labelSmall.copy(fontFamily = Lexend),
    )
}
