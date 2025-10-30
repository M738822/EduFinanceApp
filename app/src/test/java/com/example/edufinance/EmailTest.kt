package com.example.edufinance

import com.example.edufinance.ui.utils.isValidEmail
import org.junit.Assert.*
import org.junit.Test

class EmailTest {

    // Caso 1: Email válido
    // Verifica que la función isValidEmail reconozca un correo correctamente formateado
    @Test
    fun `email valido devuelve true`() {
        assertTrue(isValidEmail("marco@example.com"))  // Debe retornar true para un email válido
    }

    // Caso 2: Email inválido (sin '@')
    // Verifica que la función detecte correos mal formateados
    @Test
    fun `email sin arroba devuelve false`() {
        assertFalse(isValidEmail("marcoexample.com"))  // Debe retornar false si falta '@'
    }
}
