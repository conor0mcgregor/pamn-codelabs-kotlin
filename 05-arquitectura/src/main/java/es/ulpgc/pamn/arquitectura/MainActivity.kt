package es.ulpgc.pamn.arquitectura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import es.ulpgc.pamn.arquitectura.ui.PantallaTareas
import es.ulpgc.pamn.arquitectura.ui.TareasViewModel
import es.ulpgc.pamn.arquitectura.ui.theme.PAMNTheme

/**
 * Ejercicio 05: "Modern Android App Architecture".
 *
 * La Activity solo tiende el puente entre el ViewModel y la pantalla.
 * El estado se recolecta con `collectAsStateWithLifecycle`, que deja de
 * observar la UI cuando la app pasa a segundo plano y evita fugas.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            PAMNTheme {
                val viewModel: TareasViewModel = viewModel()
                val estado by viewModel.estado.collectAsStateWithLifecycle()

                PantallaTareas(
                    estado = estado,
                    onAgregar = viewModel::agregar,
                    onAlternar = viewModel::alternarCompletada,
                    onEliminar = viewModel::eliminar
                )
            }
        }
    }
}
