package com.example.edufinance.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edufinance.R

@Composable
fun NetworkStatusBanner(isConnected: Boolean) {
    // Controla la visibilidad del banner de estado de red con una animación
    AnimatedVisibility(
        visible = !isConnected, // El banner solo aparece cuando NO hay conexión
        enter = fadeIn(),       // Efecto de entrada: aparece suavemente
        exit = fadeOut()        // Efecto de salida: desaparece suavemente
    ) {
        // Contenedor principal del banner
        Box(
            modifier = Modifier
                .fillMaxWidth()                  // Ocupa todo el ancho de la pantalla
                .background(Color(0xFFB00020))   // Fondo rojo (color típico de error o alerta)
                .padding(12.dp),                 // Margen interno para espaciar el contenido
            contentAlignment = Alignment.Center  // Centra el contenido dentro del banner
        ) {
            // Fila para organizar el icono y el texto horizontalmente
            Row(
                verticalAlignment = Alignment.CenterVertically, // Alinea verticalmente al centro
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre los elementos
            ) {
                // Icono que representa la falta de conexión a Internet
                Image(
                    painter = painterResource(id = R.drawable.no_internet),
                    contentDescription = "Sin conexión", // Texto alternativo para accesibilidad
                    modifier = Modifier.size(24.dp)      // Tamaño del icono
                )
                // Texto informativo que notifica la falta de conexión
                Text(
                    text = "Sin conexión a Internet",
                    color = Color.White,              // Texto blanco para resaltar sobre fondo rojo
                    fontWeight = FontWeight.Bold,     // Negrita para enfatizar el mensaje
                    fontSize = 16.sp                  // Tamaño de fuente mediano
                )
            }
        }
    }
}

