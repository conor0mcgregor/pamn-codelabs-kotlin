package es.ulpgc.pamn.arquitectura.data

import es.ulpgc.pamn.arquitectura.model.Prioridad
import es.ulpgc.pamn.arquitectura.model.Tarea
import kotlinx.coroutines.flow.Flow

/**
 * Contrato de la capa de datos.
 *
 * La interfaz permite cambiar la implementación (memoria, Room, una API
 * remota...) sin modificar el ViewModel ni la interfaz de usuario. Es la "D"
 * de los principios SOLID aplicada a MVVM.
 */
interface TareaRepository {

    /** Flujo observable con el estado actual de las tareas. */
    fun observarTareas(): Flow<List<Tarea>>

    /** Añade una tarea nueva; el título se recorta antes de guardarse. */
    suspend fun agregar(titulo: String, prioridad: Prioridad)

    /** Cambia el estado completada/pendiente de una tarea. */
    suspend fun alternarCompletada(id: Int)

    /** Elimina definitivamente una tarea. */
    suspend fun eliminar(id: Int)
}
