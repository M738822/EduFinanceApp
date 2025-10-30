package com.example.edufinance.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

@Composable
fun BudgetScreen(viewModel: DashboardViewModel) {
    // Se definen variables de estado para cada categoría de gasto. Se recuerdan dentro del Composable para conservar su valor entre recomposiciones.
    var alimentos by remember { mutableStateOf("") }
    var transporte by remember { mutableStateOf("") }
    var libros by remember { mutableStateOf("") }
    var ocio by remember { mutableStateOf("") }
    var ahorro by remember { mutableStateOf("") }

    // Se obtiene el mensaje y el saldo total actual desde el ViewModel, que administra la lógica de negocio.
    val mensaje = viewModel.mensaje
    val saldoTotal = viewModel.saldoTotal

    // Se crea una lista con las categorías y su estado asociado, junto con una función para actualizar el valor.
    val campos = listOf(
        Pair("Alimentos", Pair(alimentos) { nuevo: String -> alimentos = nuevo }),
        Pair("Transporte", Pair(transporte) { nuevo: String -> transporte = nuevo }),
        Pair("Libros", Pair(libros) { nuevo: String -> libros = nuevo }),
        Pair("Ocio", Pair(ocio) { nuevo: String -> ocio = nuevo }),
        Pair("Ahorro", Pair(ahorro) { nuevo: String -> ahorro = nuevo })
    )

    // Contenedor principal que ocupa toda la pantalla y tiene un fondo con degradado vertical en tonos blancos.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.White, Color(0xFFF9F9F9))
                )
            )
            .padding(horizontal = 16.dp)
    ) {
        // Se usa LazyColumn para permitir desplazamiento vertical de los campos y mantener buena experiencia en pantallas pequeñas.
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            contentPadding = PaddingValues(bottom = 120.dp)
        ) {
            // Primer elemento de la lista: título principal del formulario.
            item {
                Text(
                    "Gasto Semanal",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF007F5F) // Verde corporativo.
                )
                Spacer(modifier = Modifier.height(16.dp)) // Espacio entre el título y los campos.
            }

            // Por cada elemento de la lista de campos, se genera dinámicamente un input con su botón.
            items(campos.size) { index ->
                val (label, campo) = campos[index]
                val valor = campo.first
                val onValueChange = campo.second

                // Fila para colocar el campo de texto y el botón en la misma línea.
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Campo de texto donde el usuario escribe el monto correspondiente a la categoría.
                    OutlinedTextField(
                        value = valor,
                        onValueChange = onValueChange,
                        label = { Text(label, color = Color(0xFF007F5F)) },
                        textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                        singleLine = true, // Limita la entrada a una sola línea.
                        modifier = Modifier
                            .weight(1f) // Ocupa mayor espacio horizontal.
                            .padding(end = 12.dp)
                    )

                    // Botón que registra el gasto ingresado en el ViewModel.
                    Button(
                        onClick = {
                            // Convierte el texto a número; si no es válido, asigna 0.0.
                            val monto = valor.toDoubleOrNull() ?: 0.0
                            // Solo registra si el monto es mayor que cero.
                            if (monto > 0) {
                                viewModel.registrarGasto(label, monto)
                                onValueChange("") // Limpia el campo después de guardar.
                            }
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .weight(0.5f) // El botón ocupa menos espacio que el campo de texto.
                            .shadow(6.dp, shape = RoundedCornerShape(12.dp)),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent // Se usa transparente para aplicar el degradado manualmente.
                        ),
                        contentPadding = PaddingValues()
                    ) {
                        // Fondo decorativo con degradado dorado que da un aspecto premium al botón.
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xFFC9A227), // Dorado oscuro
                                            Color(0xFFFFD166)  // Dorado claro
                                        )
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            // Texto del botón, en blanco para contrastar con el fondo dorado.
                            Text(
                                text = "Aceptar",
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // Sección inferior que muestra mensajes y el saldo restante.
            item {
                Spacer(modifier = Modifier.height(24.dp))
                // Si el ViewModel contiene un mensaje (por ejemplo, confirmación o error), se muestra aquí.
                if (mensaje.isNotEmpty()) {
                    Text(
                        mensaje.trim(),
                        color = Color(0xFF007F5F),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Tarjeta que muestra el saldo total restante después de los gastos.
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .shadow(8.dp, shape = RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, Color(0xFFC9A227)) // Borde dorado para resaltar.
                ) {
                    // Contenido centrado dentro de la tarjeta.
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Etiqueta descriptiva.
                        Text(
                            text = "Saldo restante",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF007F5F)
                        )
                        // Valor numérico del saldo formateado con dos decimales.
                        Text(
                            text = "$${String.format("%.2f", saldoTotal)}",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFC9A227)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(80.dp)) // Espacio al final de la pantalla para evitar recortes.
            }
        }
    }
}





















