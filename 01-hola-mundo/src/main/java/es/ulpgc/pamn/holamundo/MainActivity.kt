package es.ulpgc.pamn.holamundo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.ulpgc.pamn.holamundo.ui.theme.PAMNTheme

/**
 * Ejercicio 01 del bloque de codelabs de PAMN.
 *
 * Objetivo: comprobar que el entorno funciona y entender el ciclo
 * "estado -> recomposición -> nuevo dibujado" con un formulario mínimo.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            PAMNTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaHolaMundo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PantallaHolaMundo(modifier: Modifier = Modifier) {
    // rememberSaveable conserva el texto aunque el usuario gire el móvil
    // o el sistema mate el proceso en segundo plano.
    var nombre by rememberSaveable { mutableStateOf("") }
    var saludoMostrado by rememberSaveable { mutableStateOf(false) }
    val teclado = LocalSoftwareKeyboardController.current

    fun saludar() {
        saludoMostrado = nombre.isNotBlank()
        teclado?.hide()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Comienza a usar Android",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Primer ejercicio del bloque Kotlin + Jetpack Compose: " +
                "un formulario que saluda y demuestra cómo viaja el estado en Compose.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { texto ->
                nombre = texto
                if (texto.isBlank()) saludoMostrado = false
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("¿Cómo te llamas?") },
            placeholder = { Text("Escribe tu nombre") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { saludar() })
        )

        Button(
            onClick = { saludar() },
            enabled = nombre.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Saludar")
        }

        if (saludoMostrado) {
            TarjetaSaludo(nombre = nombre.trim())
        }
    }
}

@Composable
private fun TarjetaSaludo(nombre: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "👋", style = MaterialTheme.typography.displaySmall)
            Text(
                text = "¡Hola, $nombre!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Ya tienes tu primer saludo generado con Kotlin.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true, name = "Formulario vacío")
@Composable
private fun VistaPreviaFormulario() {
    PAMNTheme { PantallaHolaMundo() }
}
