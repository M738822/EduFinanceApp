package com.example.edufinance.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edufinance.R
import com.example.edufinance.ui.viewmodel.RemindersViewModel
import com.example.edufinance.ui.viewmodel.ReminderUi
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemindersScreen(viewModel: RemindersViewModel) {

    // Estado para el nuevo recordatorio que el usuario escribe
    var nuevo by remember { mutableStateOf("") }

    // Controla si se muestra el cuadro de diálogo de edición
    var showEdit by remember { mutableStateOf(false) }

    // Guarda temporalmente el recordatorio que se está editando
    var editing: ReminderUi? by remember { mutableStateOf(null) }

    // Lista de recordatorios observada desde el ViewModel
    val lista = viewModel.reminders

    // Mensaje del sistema (por ejemplo, confirmaciones o alertas)
    val mensaje = viewModel.mensaje

    // Formato de fecha para mostrar la hora de creación del recordatorio
    val sdf = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }

    // Estructura principal de la pantalla
    Column(
        modifier = Modifier
            .fillMaxSize()
            // Fondo con degradado vertical blanco a gris claro
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.White, Color(0xFFF9F9F9))
                )
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Encabezado principal de la pantalla
        Text(
            "Recordatorios",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF007F5F),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Contenedor con scroll para mostrar todos los recordatorios
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            contentPadding = PaddingValues(bottom = 120.dp)
        ) {
            // Sección de entrada para crear un nuevo recordatorio
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Campo de texto donde el usuario escribe su recordatorio
                    OutlinedTextField(
                        value = nuevo,
                        onValueChange = { nuevo = it },
                        label = { Text("Escribe un recordatorio", color = Color(0xFF007F5F)) },
                        textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color(0xFF007F5F),
                            unfocusedIndicatorColor = Color(0xFF007F5F),
                            cursorColor = Color(0xFF007F5F),
                            focusedLabelColor = Color(0xFF007F5F),
                            unfocusedLabelColor = Color(0xFF007F5F)
                        )
                    )

                    // Botón con degradado dorado para agregar recordatorio
                    Button(
                        onClick = {
                            // Solo agrega si el texto no está vacío
                            if (nuevo.isNotBlank()) {
                                viewModel.addReminder(nuevo)
                                nuevo = "" // Limpia el campo tras agregar
                            }
                        },
                        modifier = Modifier
                            .height(56.dp)
                            .shadow(5.dp, RoundedCornerShape(14.dp)),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues()
                    ) {
                        Box(
                            modifier = Modifier
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xFFC9A227), Color(0xFFFFD166))
                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .padding(horizontal = 20.dp, vertical = 10.dp)
                        ) {
                            Text("Agregar", color = Color.White, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            // Si no hay recordatorios, muestra un texto informativo
            if (lista.isEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Aún no hay recordatorios", color = Color.Gray)
                }
            } else {
                // Muestra cada recordatorio en la lista
                items(lista, key = { it.id }) { r ->
                    ReminderRow(
                        reminder = r,
                        dateText = sdf.format(Date(r.createdAt)),
                        onEdit = {
                            editing = r
                            showEdit = true
                        },
                        onDelete = { viewModel.deleteReminder(r.id) }
                    )
                }
                item { Spacer(modifier = Modifier.height(12.dp)) }
            }

            // Muestra un mensaje general del ViewModel (por ejemplo, "Recordatorio agregado")
            if (mensaje.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        mensaje.trim(),
                        color = Color(0xFF007F5F),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Tarjeta que muestra el total de recordatorios actuales
            item {
                Spacer(modifier = Modifier.height(20.dp))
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
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Total de recordatorios",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF007F5F)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${lista.size}",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF007F5F)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Imagen decorativa para reforzar el tema visual
                Image(
                    painter = painterResource(id = R.drawable.calendar_rafiki),
                    contentDescription = "Recordatorios imagen",
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .aspectRatio(1f)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    // Cuadro de diálogo que permite editar un recordatorio existente
    if (showEdit) {
        // Estado temporal con el texto que se edita
        var editText by remember(editing) { mutableStateOf(editing?.text.orEmpty()) }

        AlertDialog(
            onDismissRequest = { showEdit = false },
            title = { Text("Editar recordatorio", color = Color(0xFF007F5F)) },
            text = {
                OutlinedTextField(
                    value = editText,
                    onValueChange = { editText = it },
                    singleLine = false,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Modificar texto del recordatorio") },
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color(0xFF007F5F),
                        unfocusedIndicatorColor = Color(0xFF007F5F),
                        cursorColor = Color(0xFF007F5F),
                        focusedLabelColor = Color(0xFF007F5F),
                        unfocusedLabelColor = Color(0xFF007F5F)
                    )
                )
            },
            confirmButton = {
                // Al confirmar, actualiza el recordatorio en el ViewModel
                TextButton(onClick = {
                    editing?.let { viewModel.updateReminder(it.id, editText) }
                    showEdit = false
                }) { Text("Guardar", color = Color(0xFF007F5F)) }
            },
            dismissButton = {
                TextButton(onClick = { showEdit = false }) { Text("Cancelar", color = Color.Gray) }
            }
        )
    }
}

// Composable para mostrar cada recordatorio individual en una tarjeta
@Composable
private fun ReminderRow(
    reminder: ReminderUi,
    dateText: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F7F7)),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Columna con el texto y la fecha del recordatorio
            Column(Modifier.weight(1f)) {
                Text(
                    text = reminder.text,
                    fontSize = 16.sp,
                    color = Color(0xFF007F5F),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = dateText,
                    fontSize = 12.sp,
                    color = Color(0xFF5E5E5E)
                )
            }

            // Botones para editar o eliminar el recordatorio
            Row {
                TextButton(onClick = onEdit) { Text("Editar", color = Color(0xFF007F5F)) }
                TextButton(onClick = onDelete) { Text("Eliminar", color = Color(0xFFB00020)) }
            }
        }
    }
}

