package com.example.edufinance.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edufinance.ui.viewmodel.DashboardViewModel
import com.example.edufinance.R
import androidx.compose.ui.res.painterResource

// Pantalla principal del Dashboard financiero donde se muestra el saldo total y permite al usuario agregar dinero.
// Se conecta con el DashboardViewModel para acceder y modificar el estado del saldo.
@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {

    // Estado mutable que almacena temporalmente el texto que escribe el usuario en el campo de monto.
    // Se recuerda mientras la composición esté activa, evitando que se pierda el valor al recomponerse la UI.
    var monto by remember { mutableStateOf("") }

    // BOX: contenedor que permite superponer elementos (similar a un FrameLayout en Android clásico).
    // Aquí se usa como estructura base con fondo degradado y padding general.
    Box(
        modifier = Modifier
            .fillMaxSize() // Ocupa toda la pantalla
            .background(
                Brush.verticalGradient( // Fondo con degradado vertical de blanco a gris claro
                    colors = listOf(Color.White, Color(0xFFF9F9F9))
                )
            )
            .padding(16.dp) // Margen interno alrededor de todo el contenido
    ) {

        // COLUMN: organiza los elementos de forma vertical (uno debajo del otro).
        // Se centra horizontalmente el contenido para mantener simetría visual.
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Encabezado principal de la pantalla
            Text(
                "Resumen Financiero",
                style = MaterialTheme.typography.titleLarge, // Usa el estilo grande predefinido
                fontWeight = FontWeight.Bold, // Negrita para destacar
                color = Color(0xFF007F5F) // Verde institucional
            )

            Spacer(modifier = Modifier.height(16.dp)) // Espacio visual entre elementos

            // Subtítulo descriptivo
            Text(
                "Saldo Total Disponible",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF007F5F)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // CARD: tarjeta contenedora del saldo actual.
            // Se le aplica sombra, bordes redondeados y borde dorado para dar apariencia elegante.
            Card(
                modifier = Modifier
                    .fillMaxWidth() // Ocupa el ancho completo
                    .shadow(8.dp, shape = RoundedCornerShape(24.dp)), // Sombra suave
                colors = CardDefaults.cardColors(containerColor = Color.White), // Fondo blanco
                shape = RoundedCornerShape(24.dp), // Bordes redondeados
                border = BorderStroke(1.dp, Color(0xFFC9A227)) // Borde dorado delgado
            ) {
                // Contenido interno de la tarjeta (saldo total formateado)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp), // Espaciado vertical interno
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Muestra el saldo actual del ViewModel, formateado con dos decimales
                    Text(
                        "$${String.format("%.2f", viewModel.saldoTotal)}",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC9A227) // Color dorado representando prosperidad o dinero
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp)) // Espacio entre tarjeta y campo de texto

            // OUTLINEDTEXTFIELD: campo para ingresar el monto a agregar.
            // Se usa borde visible y color personalizado.
            OutlinedTextField(
                value = monto, // Valor actual del campo
                onValueChange = { monto = it }, // Se actualiza la variable 'monto' cuando el usuario escribe
                label = { Text("Agregar monto", color = Color(0xFF007F5F)) }, // Texto guía del campo
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)), // Color del texto ingresado
                singleLine = true, // Evita múltiples líneas
                modifier = Modifier.fillMaxWidth() // Ocupa el ancho del contenedor
            )

            Spacer(modifier = Modifier.height(16.dp))

            // BOTÓN: al presionarlo, se agrega el monto ingresado al saldo total.
            // Se personaliza con un degradado dorado horizontal para un efecto llamativo.
            Button(
                onClick = {
                    // Convierte el texto ingresado a número decimal (Double).
                    // Se valida que el valor sea positivo antes de agregarlo.
                    val valor = monto.toDoubleOrNull()
                    if (valor != null && valor > 0) {
                        // Llama al método del ViewModel que incrementa el saldo total.
                        // Esto actualiza el estado en toda la app de forma reactiva.
                        viewModel.agregarSaldo(valor)
                        // Limpia el campo de texto después de agregar el monto.
                        monto = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth() // El botón ocupa todo el ancho
                    .height(48.dp) // Altura estándar de botones
                    .shadow(6.dp, shape = RoundedCornerShape(12.dp)), // Sombra y bordes redondeados
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), // Se quita el color base
                contentPadding = PaddingValues() // Sin padding interno adicional
            ) {

                // BOX interno del botón, usado para aplicar un degradado dorado como fondo
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFC9A227), // Dorado oscuro (izquierda)
                                    Color(0xFFFFD166)  // Dorado claro (derecha)
                                )
                            ),
                            shape = RoundedCornerShape(12.dp) // Coincide con la forma del botón
                        ),
                    contentAlignment = Alignment.Center // Centra el texto dentro del botón
                ) {
                    // Texto visible del botón
                    Text(
                        "Agregar a saldo",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(70.dp)) // Espacio inferior antes de la imagen

            // Imagen decorativa ubicada al final del contenido.
            // Ayuda a dar un aspecto visual atractivo y refuerza el contexto financiero.
            Image(
                painter = painterResource(id = R.drawable.finance_app_cuate), // Recurso vectorial local
                contentDescription = "Imagen de finanzas", // Descripción accesible
                modifier = Modifier
                    .fillMaxWidth(0.8f) // Ocupar 80% del ancho de la pantalla
                    .height(260.dp) // Altura fija
                    .align(Alignment.CenterHorizontally) // Centrada horizontalmente
            )
        }
    }
}
