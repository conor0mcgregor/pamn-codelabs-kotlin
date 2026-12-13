@file:OptIn(ExperimentalMaterial3Api::class)

package es.ulpgc.pamn.arquitectura.ui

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.ulpgc.pamn.arquitectura.model.Prioridad
import es.ulpgc.pamn.arquitectura.model.Tarea
import es.ulpgc.pamn.arquitectura.ui.theme.PAMNTheme

/**
 * Pantalla "tonta": recibe el estado y emite eventos hacia arriba.
 *
 * No crea el ViewModel ni conoce el repositorio, de modo que se puede
 * previsualizar con `@Preview` y probar con datos inventados.
 */
@Composable
fun PantallaTareas(
    estado: EstadoTareas,
    onAgregar: (String, Prioridad) -> Unit,
    onAlternar: (Int) -> Unit,
    onEliminar: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("Tareas · MVVM") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Añadir tarea")
            }
        }
    ) { innerPadding ->
        when (estado) {
            EstadoTareas.Cargando -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "Cargando tareas…",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            is EstadoTareas.Exito -> {
                if (estado.tareas.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay tareas todavía.\nPulsa + para crear la primera.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(items = estado.tareas, key = { it.id }) { tarea ->
                            TarjetaTarea(
                                tarea = tarea,
                                onAlternar = { onAlternar(tarea.id) },
                                onEliminar = { onEliminar(tarea.id) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (mostrarDialogo) {
        DialogoNuevaTarea(
            onDescartar = { mostrarDialogo = false },
            onConfirmar = { titulo, prioridad ->
                onAgregar(titulo, prioridad)
                mostrarDialogo = false
            }
        )
    }
}

@Composable
private fun TarjetaTarea(
    tarea: Tarea,
    onAlternar: () -> Unit,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (tarea.completada) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = tarea.completada, onCheckedChange = { onAlternar() })

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tarea.titulo,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = if (tarea.completada) FontWeight.Normal else FontWeight.Medium,
                    textDecoration = if (tarea.completada) TextDecoration.LineThrough else null
                )
                Text(
                    text = "Prioridad ${tarea.prioridad.name.lowercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar ${tarea.titulo}"
                )
            }
        }
    }
}

@Composable
private fun DialogoNuevaTarea(
    onDescartar: () -> Unit,
    onConfirmar: (String, Prioridad) -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var prioridad by remember { mutableStateOf(Prioridad.NORMAL) }

    AlertDialog(
        onDismissRequest = onDescartar,
        title = { Text("Nueva tarea") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "Prioridad",
                    style = MaterialTheme.typography.labelLarge
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Prioridad.entries.forEach { opcion ->
                        FilterChip(
                            selected = prioridad == opcion,
                            onClick = { prioridad = opcion },
                            label = { Text(opcion.name.lowercase().replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirmar(titulo, prioridad) },
                enabled = titulo.isNotBlank()
            ) {
                Text("Añadir")
            }
        },
        dismissButton = {
            TextButton(onClick = onDescartar) {
                Text("Cancelar")
            }
        }
    )
}

@Preview(showBackground = true, name = "Tareas (datos de ejemplo)")
@Composable
private fun VistaPreviaTareas() {
    PAMNTheme {
        PantallaTareas(
            estado = EstadoTareas.Exito(
                listOf(
                    Tarea(1, "Repasar el ciclo de vida", completada = true),
                    Tarea(2, "Separar la UI del estado", prioridad = Prioridad.ALTA)
                )
            ),
            onAgregar = { _, _ -> },
            onAlternar = { },
            onEliminar = { }
        )
    }
}

@Preview(showBackground = true, name = "Tareas (cargando)")
@Composable
private fun VistaPreviaCargando() {
    PAMNTheme {
        PantallaTareas(
            estado = EstadoTareas.Cargando,
            onAgregar = { _, _ -> },
            onAlternar = { },
            onEliminar = { }
        )
    }
}
