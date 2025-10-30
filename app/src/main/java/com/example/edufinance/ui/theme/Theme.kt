package com.example.edufinance.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = Color.White,
    primaryContainer = GreenContainer,
    secondary = Gold,
    onSecondary = Color.White,
    background = BackgroundLight,
    surface = SurfaceLight,
    onSurface = TextDark,
    onBackground = TextDark,
    error = AccentRed
)

private val DarkColors = darkColorScheme(
    primary = GreenPrimaryDark,
    onPrimary = TextLight,
    primaryContainer = GreenContainerDark,
    secondary = GoldDark,
    onSecondary = TextLight,
    background = BackgroundDark,
    surface = SurfaceDark,
    onSurface = TextLight,
    onBackground = TextLight,
    error = AccentRed
)

// Configura el tema visual global de la aplicación EduFinance.
// Define si se usa modo oscuro, colores dinámicos (Android 12+) y tipografía.
@Composable
fun EduFinanceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Detecta automáticamente si el sistema está en modo oscuro
    dynamicColor: Boolean = true,               // Permite usar esquemas dinámicos si el dispositivo lo soporta
    content: @Composable () -> Unit             // Contenido composable al que se aplicará el tema
) {
    // Selección del esquema de color a aplicar
    val colorScheme = when {
        // Si se habilitan los colores dinámicos y el sistema es Android 12 o superior
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)  // Esquema dinámico oscuro
            else dynamicLightColorScheme(context)           // Esquema dinámico claro
        }
        // Si el usuario tiene activado el modo oscuro
        darkTheme -> DarkColors
        // En cualquier otro caso, se aplica el modo claro
        else -> LightColors
    }

    // Aplica el tema global de Material 3 con los colores y la tipografía definidos
    MaterialTheme(
        colorScheme = colorScheme,  // Esquema de colores seleccionado
        typography = Typography,    // Tipografía personalizada definida en Typography.kt
        content = content           // Contenido visual donde se aplicará el tema
    )
}
