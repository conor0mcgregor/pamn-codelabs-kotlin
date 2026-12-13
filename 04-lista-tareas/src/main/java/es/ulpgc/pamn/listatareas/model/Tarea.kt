package es.ulpgc.pamn.listatareas.model

/**
 * Modelo de una tarea del ejercicio 04.
 *
 * Es una `data class` inmutable: cuando cambia algo se crea una copia con
 * `copy(...)`. Así Compose detecta el cambio comparando referencias y puede
 * saltarse la recomposición de las filas que no han cambiado.
 */
data class Tarea(
    val id: Int,
    val titulo: String,
    val completada: Boolean = false
)
