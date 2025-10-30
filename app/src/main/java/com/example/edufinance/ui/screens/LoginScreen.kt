package com.example.edufinance.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edufinance.R

// Pantalla de inicio de sesión donde el usuario introduce su correo y contraseña.
// Incluye validación visual de campos, control de visibilidad de contraseña
// y navegación hacia registro o regreso al menú anterior.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,       // Acción que se ejecuta cuando el usuario inicia sesión correctamente
    onNavigateToRegister: () -> Unit, // Acción para navegar hacia la pantalla de registro
    onBackClick: () -> Unit           // Acción para regresar a la pantalla anterior
) {

    // -----------------------------
    // ESTADOS DE LA INTERFAZ
    // -----------------------------

    // Estado para almacenar el correo electrónico ingresado
    var email by remember { mutableStateOf("") }

    // Estado para almacenar la contraseña ingresada
    var password by remember { mutableStateOf("") }

    // Estado booleano que determina si la contraseña debe mostrarse u ocultarse
    var passwordVisible by remember { mutableStateOf(false) }

    // Variables opcionales que almacenan mensajes de error de validación para cada campo
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    // -----------------------------
    // CONTENEDOR PRINCIPAL (BOX)
    // -----------------------------
    // Box abarca toda la pantalla y aplica un fondo degradado vertical con tonos dorados y verdes.
    // El padding de 24dp evita que el contenido quede pegado a los bordes.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFE082), // Dorado claro (parte superior)
                        Color(0xFFFFF8E1), // Blanco-dorado intermedio
                        Color(0xFFF9F9F9), // Gris muy claro
                        Color(0xFFB2DFDB), // Verde pastel suave
                        Color(0xFF007F5F)  // Verde fuerte (parte inferior)
                    )
                )
            )
            .padding(24.dp)
    ) {

        // -----------------------------
        // COLUMN (CONTENIDO CENTRAL)
        // -----------------------------
        // Centra todos los elementos verticalmente y los alinea al centro horizontalmente.
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {

            // Imagen del logotipo de la app
            Image(
                painter = painterResource(id = R.drawable.logo_app),
                contentDescription = "Logo",
                modifier = Modifier.size(100.dp) // Tamaño fijo de 100dp
            )

            Spacer(Modifier.height(12.dp)) // Separación entre logo y texto

            // Nombre de la aplicación
            Text(
                "EduFinance",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF007F5F) // Verde corporativo
            )

            Spacer(Modifier.height(24.dp)) // Espacio antes del formulario

            // -----------------------------
            // CAMPO: CORREO ELECTRÓNICO
            // -----------------------------
            // Campo de texto con validación visual y teclado especializado para emails.
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it           // Actualiza el valor del campo
                    emailError = null    // Limpia mensaje de error al modificar
                },
                label = { Text("Correo electrónico") }, // Etiqueta dentro del campo
                isError = emailError != null,           // Muestra borde rojo si hay error
                singleLine = true,                      // Solo permite una línea
                modifier = Modifier.fillMaxWidth(),     // Ocupa todo el ancho disponible
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email) // Muestra teclado para emails
            )

            // Si el correo es inválido, se muestra mensaje de error en rojo
            if (emailError != null) {
                Text(emailError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(Modifier.height(12.dp))

            // -----------------------------
            // CAMPO: CONTRASEÑA
            // -----------------------------
            // Campo con opción para mostrar u ocultar la contraseña
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it          // Actualiza valor del campo
                    passwordError = null   // Limpia mensaje de error al escribir
                },
                label = { Text("Contraseña") },          // Texto descriptivo
                isError = passwordError != null,         // Si hay error, muestra borde rojo
                singleLine = true,                       // Una sola línea
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None // Si es visible, muestra texto tal cual
                else
                    PasswordVisualTransformation(), // Si no, enmascara con puntos
                trailingIcon = { // Ícono de visibilidad al final del campo
                    val icon = if (passwordVisible)
                        Icons.Filled.Visibility // Ícono de "ojo abierto"
                    else
                        Icons.Filled.VisibilityOff // Ícono de "ojo cerrado"
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(icon, contentDescription = null)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // Muestra mensaje de error si la contraseña no cumple con los criterios
            if (passwordError != null) {
                Text(passwordError!!, color = Color.Red, fontSize = 12.sp)
            }

            Spacer(Modifier.height(20.dp))

            // -----------------------------
            // BOTÓN: INICIAR SESIÓN
            // -----------------------------
            // Botón con degradado dorado, validación opcional y acción de inicio.
            Button(
                onClick = {
                    // Lógica de validación comentada para futuras pruebas o conexión con backend
                    /*
                    val validEmail = isValidEmail(email)
                    val validPassword = isValidPassword(password)
                    if (!validEmail) emailError = "Correo inválido"
                    if (!validPassword) passwordError = "Mínimo 8 caracteres, mayúsculas, minúsculas y símbolo"
                    if (validEmail && validPassword)
                        onLoginSuccess()
                    */
                    onLoginSuccess() // Actualmente siempre navega al éxito (modo demostrativo)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .shadow(6.dp, shape = RoundedCornerShape(12.dp)), // Da profundidad visual
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), // Fondo transparente (para aplicar degradado manual)
                contentPadding = PaddingValues() // Sin padding interno extra
            ) {
                // Caja interna que aplica el degradado dorado
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFC9A227), // Dorado oscuro
                                    Color(0xFFFFD166)  // Dorado claro
                                )
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center // Centra el texto
                ) {
                    // Texto del botón
                    Text(
                        "Iniciar sesión",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // -----------------------------
            // BOTÓN: IR A REGISTRO
            // -----------------------------
            // Texto que redirige al usuario si aún no tiene una cuenta.
            TextButton(onClick = onNavigateToRegister) {
                Text(
                    "¿No tienes cuenta? Regístrate",
                    color = Color(0xFF007F5F)
                )
            }

            Spacer(Modifier.height(12.dp))

            // -----------------------------
            // BOTÓN: VOLVER ATRÁS
            // -----------------------------
            // Permite regresar a la pantalla anterior (por ejemplo, al menú o presentación).
            TextButton(onClick = onBackClick) {
                Text("Volver", color = Color(0xFF007F5F))
            }
        }
    }
}












