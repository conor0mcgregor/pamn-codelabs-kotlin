package es.ulpgc.pamn.holamundo.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/*
 * Paleta propia del ejercicio. Al definir un ColorScheme completo evitamos
 * depender de los colores dinámicos del dispositivo: la app se ve igual en
 * cualquier móvil, algo útil cuando el diseño forma parte de la nota.
 */
private val AzulULPGC = Color(0xFF0B5FA5)
private val AzulClaro = Color(0xFFD6E6F5)
private val Ambar = Color(0xFFF2A900)

private val EsquemaClaro = lightColorScheme(
    primary = AzulULPGC,
    onPrimary = Color.White,
    primaryContainer = AzulClaro,
    onPrimaryContainer = Color(0xFF001E33),
    secondary = Ambar,
    onSecondary = Color(0xFF1B1B1B),
    surface = Color(0xFFFDFCFF),
    background = Color(0xFFFDFCFF)
)

private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFF9CCBF5),
    onPrimary = Color(0xFF00325A),
    primaryContainer = Color(0xFF00497F),
    onPrimaryContainer = Color(0xFFD3E4FF),
    secondary = Ambar,
    onSecondary = Color(0xFF1B1B1B),
    surface = Color(0xFF101418),
    background = Color(0xFF101418)
)

@Composable
fun PAMNTheme(
    modoOscuro: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (modoOscuro) EsquemaOscuro else EsquemaClaro,
        content = content
    )
}
