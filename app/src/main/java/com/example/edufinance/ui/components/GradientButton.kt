package com.example.edufinance.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GradientButton(
    text: String,           // Texto que se mostrará dentro del botón
    onClick: () -> Unit,    // Acción a ejecutar cuando el usuario presione el botón
    modifier: Modifier = Modifier // Permite personalizar el tamaño o posición del botón desde fuera
) {
    // Se define un botón personalizado usando los componentes de Material3
    Button(
        onClick = onClick, // Acción al hacer clic
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), // Fondo transparente para aplicar el degradado manual
        shape = RoundedCornerShape(16.dp), // Bordes redondeados
        contentPadding = PaddingValues(), // Sin relleno interno por defecto (se manejará manualmente)
        modifier = modifier
            .height(50.dp)       // Altura fija del botón
            .fillMaxWidth()      // Ocupa todo el ancho disponible
    ) {
        // Contenedor interno con el fondo degradado
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFC9A227), // Amarillo dorado
                            Color(0xFF007F5F)  // Verde oscuro
                        )
                    ),
                    shape = RoundedCornerShape(16.dp) // Bordes redondeados iguales al botón
                )
                .fillMaxSize(), // Ocupa todo el espacio dentro del botón
            contentAlignment = Alignment.Center // Centra el texto en el medio
        ) {
            // Texto del botón con estilo personalizado
            Text(
                text = text,
                color = Color.White,              // Texto blanco para contraste
                fontWeight = FontWeight.SemiBold, // Negrita ligera para mejor visibilidad
                fontSize = 16.sp                  // Tamaño de fuente mediano
            )
        }
    }
}

