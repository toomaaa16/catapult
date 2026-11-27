package com.example.catapult.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme

val LightColorScheme = lightColorScheme(
    primary = SvetloPlava,
    onPrimary = Color.Black,
    secondary = BelaMaloTamnijaPlava,
    onSecondary = Color.White,
    tertiary = Color(0xFFE0E0E0),
    background = SvetlaPozadina,
    onBackground = TamnoSiva,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceTint = SvetloPlava,
)

val DarkColorScheme = darkColorScheme(
    primary = SvetloPlava,
    onPrimary = Color.Black,
    secondary = CrnaMaloTamnijaPlava,
    onSecondary = Color.Black,
    background = TamnaPozadina,
    onBackground = SvetloSiva,
    surface = Color(0xFF1E1E1E),
    onSurface = Color.White,
    surfaceTint = SvetloPlava,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatapultTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content,
    )
}

