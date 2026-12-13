package es.ulpgc.pamn.arquitectura.ui

import es.ulpgc.pamn.arquitectura.model.Tarea

/**
 * Estado que la pantalla puede representar.
 *
 * Al modelarlo como una jerarquía sellada, el `when` de la UI es exhaustivo:
 * el compilador obliga a contemplar la carga y el éxito, y añadir un estado
 * de error en el futuro rompería la compilación hasta tratarlo.
 */
sealed interface EstadoTareas {

    /** Los datos todavía no han llegado. */
    data object Cargando : EstadoTareas

    /** Hay datos listos para pintar. */
    data class Exito(val tareas: List<Tarea>) : EstadoTareas
}
