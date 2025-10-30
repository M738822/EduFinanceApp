package com.example.edufinance

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.edufinance.ui.screens.RegisterScreen
import com.example.edufinance.ui.theme.EduFinanceTheme
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test

class RegisterEmailUITest {

    // Regla de Compose para ejecutar tests de UI
    @get:Rule
    val composeTestRule = createComposeRule()

    // Caso 1: Correo válido
    // Verifica que al ingresar datos correctos, el registro se completa exitosamente
    @Test
    fun ingresarCorreoValido_registroExitoso() {
        var registroExitoso = false  // Variable para capturar si la acción de registro se completó

        // Configura la pantalla de RegisterScreen para test
        composeTestRule.setContent {
            EduFinanceTheme {
                RegisterScreen (
                    onRegisterSuccess = { registroExitoso = true },  // Callback si registro es exitoso
                    onNavigateToLogin = {},
                    onBackClick = {}
                )
            }
        }

        // Simula la entrada de texto en los campos de la pantalla
        composeTestRule.onNodeWithText("Nombre completo").performTextInput("Marco Pérez")
        composeTestRule.onNodeWithText("Correo electrónico").performTextInput("marco@test.com")
        composeTestRule.onNodeWithText("Contraseña").performTextInput("Abcdef@123")

        // Simula el click en el botón de registro
        composeTestRule.onNodeWithText("Registrarse").performClick()

        // Verifica que el registro se haya completado exitosamente
        assertTrue("El registro debería completarse correctamente con un correo válido.", registroExitoso)
    }

    // Caso 2: Correo inválido (sin arroba)
    // Verifica que al ingresar un correo inválido, se muestre un mensaje de error y no se registre
    @Test
    fun ingresarCorreoInvalido_muestraError() {
        var registroExitoso = false  // Variable para capturar si la acción de registro se completó

        // Configura la pantalla de RegisterScreen para test
        composeTestRule.setContent {
            EduFinanceTheme {
                RegisterScreen(
                    onRegisterSuccess = { registroExitoso = true },
                    onNavigateToLogin = {},
                    onBackClick = {}
                )
            }
        }

        // Simula la entrada de texto, dejando el correo inválido (sin '@')
        composeTestRule.onNodeWithText("Nombre completo").performTextInput("Marco Pérez")
        composeTestRule.onNodeWithText("Correo electrónico").performTextInput("marcotest.com")
        composeTestRule.onNodeWithText("Contraseña").performTextInput("Abcdef@123")

        // Simula el click en el botón de registro
        composeTestRule.onNodeWithText("Registrarse").performClick()

        // Verifica que aparezca el mensaje de error esperado en la UI
        composeTestRule.onNodeWithText("Correo inválido")
            .assertExists("No se mostró el mensaje de error esperado para correo inválido.")

        // Verifica que el registro no se haya completado
        assertFalse("El registro no debería completarse con un correo inválido.", registroExitoso)
    }
}
