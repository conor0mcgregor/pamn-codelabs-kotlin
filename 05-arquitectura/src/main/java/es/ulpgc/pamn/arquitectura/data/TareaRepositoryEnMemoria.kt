package es.ulpgc.pamn.arquitectura.data

import es.ulpgc.pamn.arquitectura.model.Prioridad
import es.ulpgc.pamn.arquitectura.model.Tarea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext

/**
 * Implementación en memoria del repositorio.
 *
 * Se usa un `object` para que el ViewModel pueda construirse sin inyección de
 * dependencias. Los `delay` y el cambio a `Dispatchers.Default` simulan el
 * coste de una consulta real, de forma que la pantalla de carga se ve de
 * verdad y el hilo principal nunca se bloquea.
 */
object TareaRepositoryEnMemoria : TareaRepository {

    private val tareas = MutableStateFlow(
        listOf(
            Tarea(1, "Repasar el ciclo de vida de una Activity", completada = true),
            Tarea(2, "Separar la UI del estado con un ViewModel", prioridad = Prioridad.ALTA),
            Tarea(3, "Documentar el repositorio en el README.md", prioridad = Prioridad.BAJA)
        )
    )

    override fun observarTareas(): Flow<List<Tarea>> = flow {
        delay(700)      // latencia simulada de la "base de datos"
        emitAll(tareas)
    }

    override suspend fun agregar(titulo: String, prioridad: Prioridad) {
        withContext(Dispatchers.Default) {
            delay(150)
            val siguienteId = (tareas.value.maxOfOrNull { it.id } ?: 0) + 1
            tareas.update { actuales ->
                actuales + Tarea(
                    id = siguienteId,
                    titulo = titulo.trim(),
                    prioridad = prioridad
                )
            }
        }
    }

    override suspend fun alternarCompletada(id: Int) {
        withContext(Dispatchers.Default) {
            tareas.update { actuales ->
                actuales.map { tarea ->
                    if (tarea.id == id) tarea.copy(completada = !tarea.completada) else tarea
                }
            }
        }
    }

    override suspend fun eliminar(id: Int) {
        withContext(Dispatchers.Default) {
            tareas.update { actuales -> actuales.filterNot { it.id == id } }
        }
    }
}
