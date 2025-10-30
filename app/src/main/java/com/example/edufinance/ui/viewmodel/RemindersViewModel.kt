package com.example.edufinance.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import java.util.concurrent.atomic.AtomicLong

// Clase que representa un recordatorio en la UI
data class ReminderUi(
    val id: Long,                 // Identificador único del recordatorio
    val text: String,             // Texto del recordatorio
    val createdAt: Long = System.currentTimeMillis()  // Timestamp de creación
)

// ViewModel que maneja la lista de recordatorios
class RemindersViewModel : ViewModel() {

    // Generador de IDs únicos para cada recordatorio
    private val genId = AtomicLong(1L)

    // Lista reactiva de recordatorios; la UI se actualizará automáticamente al modificarla
    val reminders = mutableStateListOf<ReminderUi>()

    // Mensaje para notificaciones de acciones (agregar, actualizar, eliminar)
    var mensaje: String = ""
        private set  // Solo puede modificarse desde el ViewModel

    // Función para agregar un nuevo recordatorio
    fun addReminder(text: String) {
        val t = text.trim()  // Elimina espacios al inicio y final
        if (t.isEmpty()) return  // No agrega recordatorios vacíos
        // Inserta el nuevo recordatorio al inicio de la lista
        reminders.add(0, ReminderUi(id = genId.getAndIncrement(), text = t))
        mensaje = "Recordatorio agregado"
    }

    // Función para actualizar el texto de un recordatorio existente
    fun updateReminder(id: Long, newText: String) {
        val t = newText.trim()
        if (t.isEmpty()) return  // No permite actualizar a texto vacío
        // Busca el índice del recordatorio con el ID dado
        val idx = reminders.indexOfFirst { it.id == id }
        if (idx != -1) {
            // Crea una copia del recordatorio con el nuevo texto (inmutabilidad)
            reminders[idx] = reminders[idx].copy(text = t)
            mensaje = "Recordatorio actualizado"
        }
    }

    // Función para eliminar un recordatorio por su ID
    fun deleteReminder(id: Long) {
        // Remueve todos los recordatorios que coincidan con el ID
        reminders.removeAll { it.id == id }
        mensaje = "Recordatorio eliminado"
    }
}


