package com.example.edufinance.ui.model

// Clase de datos que representa un presupuesto semanal dividido por categorías específicas
data class WeeklyBudget(
    var alimentos: Double = 0.0,    // Monto destinado a comida y bebidas
    var transporte: Double = 0.0,   // Monto usado en transporte (autobús, taxi, gasolina, etc.)
    var libros: Double = 0.0,       // Gastos relacionados con educación o material de estudio
    var ocio: Double = 0.0,         // Dinero dedicado a actividades recreativas o entretenimiento
    var ahorro: Double = 0.0        // Parte del presupuesto guardada como ahorro
) {
    // Calcula la suma total del presupuesto semanal
    fun total(): Double {
        return alimentos + transporte + libros + ocio + ahorro
    }
}




