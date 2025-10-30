package com.example.edufinance.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edufinance.R
import com.example.edufinance.ui.viewmodel.DashboardViewModel

@Composable
fun SavingsScreen(viewModel: DashboardViewModel) {
    // Obtiene los valores actuales de ahorro y saldo desde el ViewModel
    val ahorroActual = viewModel.weeklyBudget.ahorro
    val saldoDisponible = viewModel.saldoTotal

    // Variables locales para capturar los montos ingresados y mostrar mensajes dinámicos
    var montoAhorro by remember { mutableStateOf("") }
    var montoRetiro by remember { mutableStateOf("") }
    var mensajeLocal by remember { mutableStateOf("") }

    // Estructura principal con desplazamiento vertical
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(bottom = 120.dp)
    ) {
        // Encabezado y tarjeta del monto total ahorrado
        item {
            Text(
                "Ahorros",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF007F5F)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Tarjeta que muestra el total acumulado de ahorro
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, shape = RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, Color(0xFFC9A227))
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Total Ahorrado",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF007F5F)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "$${String.format("%.2f", ahorroActual)}",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC9A227)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // Sección para agregar dinero al ahorro
        item {
            OutlinedTextField(
                value = montoAhorro,
                onValueChange = { montoAhorro = it },
                label = { Text("Agregar monto al ahorro", color = Color(0xFF007F5F)) },
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Botón para guardar dinero en ahorros
            Button(
                onClick = {
                    val monto = montoAhorro.toDoubleOrNull() ?: 0.0
                    when {
                        monto <= 0 -> mensajeLocal = "Ingrese un monto válido."
                        monto > saldoDisponible -> mensajeLocal = "Saldo insuficiente para transferir."
                        else -> {
                            // Llama al método del ViewModel para registrar el ahorro
                            viewModel.registrarGasto("Ahorro", monto)
                            mensajeLocal =
                                "Se han transferido $${String.format("%.2f", monto)} al ahorro"
                            montoAhorro = ""
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .shadow(6.dp, shape = RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues()
            ) {
                // Fondo degradado y texto del botón
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xFFC9A227), Color(0xFFFFD166))
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Guardar en Ahorros",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // Sección para retirar dinero del ahorro
        item {
            OutlinedTextField(
                value = montoRetiro,
                onValueChange = { montoRetiro = it },
                label = { Text("Retirar monto del ahorro", color = Color(0xFF007F5F)) },
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Botón para retirar fondos del ahorro
            Button(
                onClick = {
                    val monto = montoRetiro.toDoubleOrNull() ?: 0.0
                    when {
                        monto <= 0 -> mensajeLocal = "Ingrese un monto válido."
                        monto > ahorroActual -> mensajeLocal = "No hay suficiente ahorro."
                        else -> {
                            // Llama al método del ViewModel para realizar el retiro
                            viewModel.retirarDeAhorro(monto)
                            mensajeLocal = viewModel.mensaje
                            montoRetiro = ""
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .shadow(6.dp, shape = RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues()
            ) {
                // Fondo degradado y texto del botón
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xFFC9A227), Color(0xFFFFD166))
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Retirar de Ahorros",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // Muestra mensajes dinámicos (errores o confirmaciones)
        if (mensajeLocal.isNotEmpty()) {
            item {
                Text(
                    text = mensajeLocal,
                    color = Color(0xFF007F5F),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // Imagen ilustrativa centrada al final de la pantalla
        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.savings),
                    contentDescription = "Ahorros",
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .aspectRatio(1f)
                )
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
