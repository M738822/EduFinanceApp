package com.example.edufinance.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import com.example.edufinance.ui.utils.isValidEmail
import com.example.edufinance.ui.utils.isValidPassword
import androidx.compose.material3.TextFieldDefaults

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,    // Acción al registrarse correctamente
    onNavigateToLogin: () -> Unit,    // Acción que lleva a la pantalla de inicio de sesión
    onBackClick: () -> Unit           // Acción que regresa a la pantalla anterior
) {
    // Variables que almacenan los valores de los campos de texto del formulario
    var name by remember { mutableStateOf("") }          // Nombre completo del usuario
    var email by remember { mutableStateOf("") }         // Correo electrónico
    var password by remember { mutableStateOf("") }      // Contraseña
    var passwordVisible by remember { mutableStateOf(false) } // Controla si se muestra la contraseña o no

    // Variables que guardan los mensajes de error cuando el correo o contraseña no son válidos
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    // Contenedor principal de la pantalla de registro
    Box(
        modifier = Modifier
            .fillMaxSize()
            // Fondo con un degradado vertical en tonos dorado y verde
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFE082), // Dorado claro
                        Color(0xFFFFF8E1), // Blanco-dorado suave
                        Color(0xFFF9F9F9), // Blanco neutro
                        Color(0xFFB2DFDB), // Verde pálido
                        Color(0xFF007F5F), // Verde principal
                    )
                )
            )
            .padding(24.dp)
    ) {
        // Disposición en columna centrada vertical y horizontalmente
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Muestra el logo de la app en la parte superior
            Image(
                painter = painterResource(id = R.drawable.logo_app),
                contentDescription = "Logo EduFinance",
                modifier = Modifier.size(100.dp)
            )

            Spacer(Modifier.height(12.dp))
            // Título de la pantalla
            Text(
                "Crear cuenta",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF007F5F)
            )
            Spacer(Modifier.height(24.dp))

            // === Campo para el nombre completo ===
            OutlinedTextField(
                value = name,
                onValueChange = { name = it }, // Actualiza el valor cada vez que el usuario escribe
                label = { Text("Nombre completo", color = Color(0xFF007F5F)) },
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                singleLine = true, // Evita que el campo crezca verticalmente
                modifier = Modifier.fillMaxWidth(),
                // Personalización de colores del campo
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color(0xFF007F5F),
                    unfocusedIndicatorColor = Color(0xFF007F5F),
                    cursorColor = Color(0xFF007F5F),
                    focusedLabelColor = Color(0xFF007F5F),
                    unfocusedLabelColor = Color(0xFF007F5F)
                )
            )

            Spacer(Modifier.height(12.dp))

            // === Campo para el correo electrónico ===
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; emailError = null }, // Limpia error al escribir
                label = { Text("Correo electrónico", color = Color(0xFF007F5F)) },
                isError = emailError != null, // Marca el campo en rojo si hay error
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), // Configura teclado tipo email
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color(0xFF007F5F),
                    unfocusedIndicatorColor = Color(0xFF007F5F),
                    cursorColor = Color(0xFF007F5F),
                    focusedLabelColor = Color(0xFF007F5F),
                    unfocusedLabelColor = Color(0xFF007F5F)
                )
            )
            // Mensaje de error si el correo no es válido
            if (emailError != null)
                Text(emailError!!, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(12.dp))

            // === Campo para la contraseña ===
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; passwordError = null }, // Limpia error al escribir
                label = { Text("Contraseña", color = Color(0xFF007F5F)) },
                isError = passwordError != null, // Indica error si el campo no cumple los criterios
                singleLine = true,
                // Determina si se muestra la contraseña o se oculta con puntos
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                // Ícono que permite alternar entre mostrar y ocultar contraseña
                trailingIcon = {
                    val icon = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(icon, contentDescription = null, tint = Color(0xFF007F5F))
                    }
                },
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF007F5F)),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color(0xFF007F5F),
                    unfocusedIndicatorColor = Color(0xFF007F5F),
                    focusedLabelColor = Color(0xFF007F5F),
                    unfocusedLabelColor = Color(0xFF007F5F),
                    cursorColor = Color(0xFF007F5F)
                )
            )
            // Mensaje de error si la contraseña no es válida
            if (passwordError != null)
                Text(passwordError!!, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(24.dp))

            // === Botón principal "Registrarse" con efecto dorado ===
            Button(
                onClick = {
                    // Validaciones de correo y contraseña
                    val validEmail = isValidEmail(email)
                    val validPassword = isValidPassword(password)

                    // Si no son válidos, muestra los mensajes de error
                    if (!validEmail) emailError = "Correo inválido"
                    if (!validPassword) passwordError = "Mínimo 8 caracteres, mayúsculas, minúsculas y símbolo"

                    // Si ambos son válidos, ejecuta la acción de éxito
                    if (validEmail && validPassword) {
                        onRegisterSuccess()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp)), // Sombra para resaltar el botón
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), // Fondo transparente (lo pinta el gradiente)
                contentPadding = PaddingValues()
            ) {
                // Capa interior con degradado dorado y texto centrado
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xFFD4AF37), Color(0xFFFFE47A)) // Degradado de dorado a amarillo
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Registrarse",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
            // Botón de texto para ir al inicio de sesión
            TextButton(onClick = onNavigateToLogin) {
                Text("¿Ya tienes cuenta? Inicia sesión", color = Color(0xFF007F5F))
            }
            Spacer(Modifier.height(8.dp))
            // Botón de texto para regresar atrás
            TextButton(onClick = onBackClick) {
                Text("Volver", color = Color(0xFF007F5F))
            }
        }
    }
}





