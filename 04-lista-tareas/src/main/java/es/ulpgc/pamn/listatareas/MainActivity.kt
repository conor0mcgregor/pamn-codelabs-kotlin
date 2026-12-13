package es.ulpgc.pamn.listatareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.ulpgc.pamn.listatareas.model.Tarea
import es.ulpgc.pamn.listatareas.ui.theme.PAMNTheme

/**
 * Ejercicio 04: "Jetpack Compose".
 *
 * Lista dinámica con estado, listas perezosas (`LazyColumn`), claves estables
 * y una animación de progreso. Todo el estado vive en la pantalla; el
 * ejercicio 05 lo moverá a un ViewModel.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            PAMNTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaTareas(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

private val tareasIniciales = listOf(
    Tarea(id = 1, titulo = "Ver los codelabs de Android", completada = true),
    Tarea(id = 2, titulo = "Practicar Column, Row y Box"),
    Tarea(id = 3, titulo = "Subir el repositorio a GitHub")
)

@Composable
fun PantallaTareas(modifier: Modifier = Modifier) {
    // Una lista inmutable dentro de mutableStateOf: cada cambio crea una lista
    // nueva y Compose sabe exactamente cuándo debe volver a dibujar.
    var tareas by remember { mutableStateOf(tareasIniciales) }
    var nuevaTarea by remember { mutableStateOf("") }
    var siguienteId by remember { mutableStateOf(tareasIniciales.size + 1) }

    val completadas = tareas.count { it.completada }
    val progreso by animateFloatAsState(
        targetValue = if (tareas.isEmpty()) 0f else completadas.toFloat() / tareas.size,
        label = "progreso"
    )

    fun anadirTarea() {
        val titulo = nuevaTarea.trim()
        if (titulo.isEmpty()) return
        tareas = tareas + Tarea(id = siguienteId, titulo = titulo)
        siguienteId += 1
        nuevaTarea = ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Mis tareas",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "$completadas de ${tareas.size} completadas",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(12.dp))

        LinearProgressIndicator(
            progress = { progreso },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = nuevaTarea,
                onValueChange = { nuevaTarea = it },
                modifier = Modifier.weight(1f),
                label = { Text("Nueva tarea") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { anadirTarea() })
            )
            Button(
                onClick = { anadirTarea() },
                enabled = nuevaTarea.isNotBlank()
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Añadir tarea",
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        if (tareas.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🎉", style = MaterialTheme.typography.displayMedium)
                    Text(
                        text = "No queda nada pendiente",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = tareas, key = { tarea -> tarea.id }) { tarea ->
                    FilaTarea(
                        tarea = tarea,
                        onCambiarEstado = {
                            tareas = tareas.map { actual ->
                                if (actual.id == tarea.id) {
                                    actual.copy(completada = !actual.completada)
                                } else {
                                    actual
                                }
                            }
                        },
                        onEliminar = { tareas = tareas.filterNot { it.id == tarea.id } }
                    )
                }
                item {
                    TextButton(
                        onClick = { tareas = emptyList() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Borrar todas")
                    }
                }
            }
        }
    }
}

@Composable
private fun FilaTarea(
    tarea: Tarea,
    onCambiarEstado: () -> Unit,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = if (tarea.completada) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = tarea.completada,
                onCheckedChange = { onCambiarEstado() }
            )
            Text(
                text = tarea.titulo,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge,
                textDecoration = if (tarea.completada) {
                    TextDecoration.LineThrough
                } else {
                    TextDecoration.None
                }
            )
            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar ${tarea.titulo}"
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Lista de tareas")
@Composable
private fun VistaPreviaTareas() {
    PAMNTheme {
        Surface { PantallaTareas() }
    }
}
