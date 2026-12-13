package es.ulpgc.pamn.arquitectura.model

/**
 * Entidad de dominio del ejercicio 05.
 *
 * No depende de Android ni de Compose: podría reutilizarse en una capa de
 * datos real (Room, Retrofit...) sin tocar la interfaz.
 */
data class Tarea(
    val id: Int,
    val titulo: String,
    val completada: Boolean = false,
    val prioridad: Prioridad = Prioridad.NORMAL
)

enum class Prioridad { BAJA, NORMAL, ALTA }
