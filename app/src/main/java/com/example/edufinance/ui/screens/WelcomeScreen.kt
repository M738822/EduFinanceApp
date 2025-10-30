package com.example.edufinance.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,        // Permite aplicar modificaciones externas a la pantalla
    onLoginClick: () -> Unit,            // Acción ejecutada al presionar el botón de inicio de sesión
    onRegisterClick: () -> Unit          // Acción ejecutada al presionar el botón de registro
) {
    // Contenedor principal que organiza los elementos verticalmente y centra el contenido
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                // Fondo con degradado vertical desde tonos dorados hasta verdes suaves
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFE082), // dorado claro
                        Color(0xFFFFF8E1), // blanco-dorado muy suave
                        Color(0xFFF9F9F9),
                        Color(0xFFB2DFDB), // verde muy suave
                        Color(0xFF007F5F)  // verde oscuro
                    )
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,  // Centra los elementos horizontalmente
        verticalArrangement = Arrangement.Center              // Centra el contenido verticalmente
    ) {
        // Imagen del logotipo principal de la aplicación
        Image(
            painter = painterResource(id = R.drawable.logo_app),
            contentDescription = "Logo",
            modifier = Modifier.size(200.dp)
        )

        Spacer(Modifier.height(16.dp))

        // Título principal de la pantalla (nombre de la app)
        Text(
            text = "EduFinance",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF007F5F)
        )

        Spacer(Modifier.height(40.dp))

        // Botón para navegar a la pantalla de inicio de sesión
        Button(
            onClick = onLoginClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .shadow(6.dp, RoundedCornerShape(12.dp)), // Sombra y bordes redondeados
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), // Color base transparente para aplicar degradado
            contentPadding = PaddingValues()
        ) {
            // Fondo degradado del botón y texto centrado
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color(0xFFC9A227), Color(0xFFFFD166)) // Degradado dorado
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Iniciar Sesión",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Botón para navegar a la pantalla de registro
        Button(
            onClick = onRegisterClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .shadow(6.dp, RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            contentPadding = PaddingValues()
        ) {
            // Fondo degradado y texto centrado, igual al botón de inicio de sesión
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
                    "Registrarse",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}














