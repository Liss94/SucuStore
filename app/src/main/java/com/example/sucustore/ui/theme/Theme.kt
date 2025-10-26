package com.example.sucustore.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Typography
import androidx.compose.material3.Shapes

// 🎨 Paleta de colores totalmente blanca
private val WhiteColors = lightColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    secondary = Color.White,
    tertiary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black
)

// 🧱 Tipografía y formas por defecto
private val AppTypography = Typography()
private val AppShapes = Shapes()

// 🌗 Tema base (pantalla completamente blanca)
@Composable
fun ThemeMaterial3DayNightNoActionBar(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WhiteColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
