package com.example.edufinance.ui.utils

// Función que valida si una contraseña cumple con los requisitos de seguridad definidos
fun isValidPassword(password: String): Boolean {
    // Expresión regular que exige:
    // - Al menos una letra minúscula
    // - Al menos una letra mayúscula
    // - Al menos un carácter especial (@, #, $, %, ^, &, +, =, !, ?, .)
    // - Longitud mínima de 8 caracteres
    val passwordRegex = Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*[@#\$%^&+=!?.]).{8,}\$")

    // Retorna true si la contraseña cumple con la expresión regular, false en caso contrario
    return passwordRegex.matches(password)
}

// Función que valida si un correo electrónico tiene el formato correcto
fun isValidEmail(email: String): Boolean {
    // Expresión regular que valida:
    // - Caracteres válidos antes del símbolo "@"
    // - Un dominio después del "@"
    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

    // Retorna true si el correo coincide con el formato válido, false si no
    return emailRegex.matches(email)
}






