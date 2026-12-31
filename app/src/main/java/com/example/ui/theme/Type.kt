package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val RubikFontFamily = FontFamily(
    Font(R.font.rubik, FontWeight.Normal),
    Font(R.font.rubik_medium, FontWeight.Medium),
    Font(R.font.rubik_semibold, FontWeight.SemiBold),
)

// Escala M3 ajustada para niños de 6 a 10 años.
// Mínimo 14.sp en cualquier rol. Mismos valores que los estilos "Kids M3" del Figma.
private fun style(size: Int, line: Int, weight: FontWeight) = TextStyle(
    fontFamily = RubikFontFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
)

val Typography = Typography(
    displayLarge = style(57, 64, FontWeight.SemiBold),
    displayMedium = style(54, 60, FontWeight.SemiBold),    // Puntaje "08 / 10"
    displaySmall = style(36, 44, FontWeight.SemiBold),
    headlineLarge = style(32, 40, FontWeight.SemiBold),
    headlineMedium = style(30, 36, FontWeight.SemiBold),   // "Great job!", "The Cube"
    headlineSmall = style(24, 32, FontWeight.SemiBold),
    titleLarge = style(22, 28, FontWeight.SemiBold),       // TopAppBar, pregunta del quiz, frente de flashcard
    titleMedium = style(18, 24, FontWeight.SemiBold),      // Nombre de figura, títulos de tarjeta
    titleSmall = style(16, 24, FontWeight.SemiBold),       // "Elements", "How is it made?"
    bodyLarge = style(16, 24, FontWeight.Normal),          // Texto para leer
    bodyMedium = style(16, 22, FontWeight.Normal),
    bodySmall = style(14, 20, FontWeight.Normal),
    labelLarge = style(18, 24, FontWeight.SemiBold),       // Botones y opciones del quiz
    labelMedium = style(14, 20, FontWeight.Medium),        // NavigationBar, "(Corners)", insignias
    labelSmall = style(14, 20, FontWeight.Medium),
)
