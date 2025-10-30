package com.example.edufinance.ui.model

// Clase de datos (data class) que define la estructura básica de una transacción financiera
data class Transaction(
    val id: Int,              // Identificador único para distinguir cada transacción
    val monto: Double,        // Valor monetario de la transacción (positivo o negativo según el tipo)
    val tipo: String,         // Indica si la transacción es un "Ingreso" o un "Gasto"
    val fecha: String         // Fecha en formato texto cuando ocurrió la transacción
)




