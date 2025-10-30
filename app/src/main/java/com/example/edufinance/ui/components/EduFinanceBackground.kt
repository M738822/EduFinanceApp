package com.example.edufinance.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Composable
fun EduFinanceBackground(content: @Composable () -> Unit) {
    // Se define un contenedor tipo Box que ocupará toda la pantalla
    Box(
        modifier = Modifier
            // Hace que el Box llene todo el espacio disponible del contenedor padre
            .fillMaxSize()
            // Aplica un fondo con un degradado vertical
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        // Colores del degradado (de arriba hacia abajo)
                        Color(0xFFFDFCFB), // Blanco ligeramente cálido
                        Color(0xFFE8F5E9), // Verde muy claro
                        Color(0xFFD8EFD3)  // Verde suave
                    )
                )
            )
    ) {
        // Muestra el contenido que se pasa como parámetro dentro del fondo degradado
        content()
    }
}

