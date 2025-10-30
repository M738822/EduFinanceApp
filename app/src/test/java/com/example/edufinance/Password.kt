package com.example.edufinance

import com.example.edufinance.ui.utils.isValidPassword
import org.junit.Assert.*
import org.junit.Test

class PasswordTest {

    // Caso 1: Contraseña válida
    // Verifica que la función isValidPassword acepte una contraseña que cumple con los criterios
    @Test
    fun `password valida devuelve true`() {
        assertTrue(isValidPassword("Hola123!"))  // Debe retornar true: contiene mayúscula, minúscula, número y símbolo
    }

    // Caso 2: Contraseña inválida (sin mayúscula)
    // Verifica que la función detecte una contraseña que no cumple con los criterios
    @Test
    fun `password sin mayuscula devuelve false`() {
        assertFalse(isValidPassword("hola123!"))  // Debe retornar false: falta al menos una letra mayúscula
    }
}
