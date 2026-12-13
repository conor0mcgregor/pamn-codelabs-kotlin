package es.ulpgc.pamn.arquitectura.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.ulpgc.pamn.arquitectura.data.TareaRepository
import es.ulpgc.pamn.arquitectura.data.TareaRepositoryEnMemoria
import es.ulpgc.pamn.arquitectura.model.Prioridad
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel del ejercicio 05.
 *
 * - Sobrevive a los cambios de configuración (giro de pantalla) porque no
 *   guarda referencias a la Activity ni a composables.
 * - Expone un único `StateFlow` de solo lectura: la UI nunca puede modificar
 *   el estado a mano, solo enviar eventos (`agregar`, `alternar`, `eliminar`).
 * - `SharingStarted.WhileSubscribed(5_000)` mantiene la recolección cinco
 *   segundos después de que la pantalla deje de observarla, para no recargar
 *   los datos al girar el dispositivo.
 *
 * El repositorio tiene un valor por defecto para poder crear el ViewModel con
 * `viewModel()`; en un proyecto real se inyectaría con Hilt o un contenedor
 * manual de dependencias.
 */
class TareasViewModel(
    private val repositorio: TareaRepository = TareaRepositoryEnMemoria
) : ViewModel() {

    val estado: StateFlow<EstadoTareas> = repositorio.observarTareas()
        .map { tareas -> EstadoTareas.Exito(tareas) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EstadoTareas.Cargando
        )

    fun agregar(titulo: String, prioridad: Prioridad) {
        if (titulo.isBlank()) return
        viewModelScope.launch {
            repositorio.agregar(titulo, prioridad)
        }
    }

    fun alternarCompletada(id: Int) {
        viewModelScope.launch {
            repositorio.alternarCompletada(id)
        }
    }

    fun eliminar(id: Int) {
        viewModelScope.launch {
            repositorio.eliminar(id)
        }
    }
}
