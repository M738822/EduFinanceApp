package com.example.edufinance.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.edufinance.ui.model.WeeklyBudget

// ViewModel que maneja la lógica de la pantalla principal (Dashboard)
class DashboardViewModel : ViewModel() {

    // Saldo total disponible del usuario (estado reactivo)
    // `mutableStateOf` permite que la UI se actualice automáticamente cuando cambie el valor
    var saldoTotal by mutableStateOf(0.0)
        private set  // Solo puede modificarse dentro del ViewModel, no desde la UI

    // Presupuesto semanal dividido por categorías (estado reactivo)
    // Contiene montos para alimentos, transporte, libros, ocio y ahorro
    var weeklyBudget by mutableStateOf(WeeklyBudget())
        private set

    // Mensajes que se muestran al usuario (errores o confirmaciones)
    // Se puede usar en la UI para mostrar notificaciones o alertas
    var mensaje by mutableStateOf("")
        private set

    // Función para agregar dinero al saldo total
    // Se puede usar para depósitos, ingresos o devoluciones
    fun agregarSaldo(monto: Double) {
        saldoTotal += monto
    }

    // Función para actualizar todo el presupuesto semanal de golpe
    // Verifica que el total de los gastos no exceda el saldo disponible
    fun actualizarBudget(
        alimentos: Double,
        transporte: Double,
        libros: Double,
        ocio: Double,
        ahorro: Double
    ) {
        val totalGasto = alimentos + transporte + libros + ocio + ahorro

        if (totalGasto > saldoTotal) {
            // Mensaje de error si no hay suficiente saldo
            mensaje += "Saldo insuficiente, modifique los campos\n"
        } else {
            // Actualiza el presupuesto semanal y descuenta el total del saldo
            weeklyBudget = WeeklyBudget(alimentos, transporte, libros, ocio, ahorro)
            saldoTotal -= totalGasto
            mensaje += "Presupuesto actualizado\n"
        }
    }

    // Función para registrar un gasto en una categoría específica
    // Permite ir sumando gastos parciales a cada categoría
    fun registrarGasto(categoria: String, monto: Double) {
        if (monto > saldoTotal) {
            // Mensaje de error si el gasto excede el saldo disponible
            mensaje += "Saldo insuficiente para $categoria. Por favor modifique el campo\n"
        } else {
            // Actualiza la categoría correspondiente usando copy() para mantener la inmutabilidad
            weeklyBudget = when (categoria) {
                "Alimentos" -> weeklyBudget.copy(alimentos = weeklyBudget.alimentos + monto)
                "Transporte" -> weeklyBudget.copy(transporte = weeklyBudget.transporte + monto)
                "Libros" -> weeklyBudget.copy(libros = weeklyBudget.libros + monto)
                "Ocio" -> weeklyBudget.copy(ocio = weeklyBudget.ocio + monto)
                "Ahorro" -> weeklyBudget.copy(ahorro = weeklyBudget.ahorro + monto)
                else -> weeklyBudget  // No hace nada si la categoría no existe
            }
            saldoTotal -= monto  // Descuenta el gasto del saldo total
            mensaje += "$categoria registrado: $${String.format("%.2f", monto)}\n"
        }
    }

    // Función para limpiar los mensajes del usuario
    // Útil para borrar alertas antiguas en la UI
    fun limpiarMensaje() {
        mensaje = ""
    }

    // Función para retirar dinero del ahorro
    // Permite devolver dinero de la categoría ahorro al saldo total
    fun retirarDeAhorro(monto: Double) {
        if (monto > 0 && monto <= weeklyBudget.ahorro) {
            weeklyBudget = weeklyBudget.copy(ahorro = weeklyBudget.ahorro - monto)
            saldoTotal += monto
            mensaje = "Se retiraron $${String.format("%.2f", monto)} del ahorro\n"
        } else if (monto > weeklyBudget.ahorro) {
            // Mensaje si el monto solicitado excede el ahorro disponible
            mensaje = "No tienes suficiente ahorro para retirar.\n"
        } else {
            // Mensaje si el monto es inválido (negativo o cero)
            mensaje = "Monto inválido.\n"
        }
    }
}











