package es.ulpgc.pamn.tarjetapresentacion.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Indigo = Color(0xFF4338CA)
private val IndigoSuave = Color(0xFFE0E7FF)
private val Lima = Color(0xFFD9F99D)

private val EsquemaClaro = lightColorScheme(
    primary = Indigo,
    onPrimary = Color.White,
    primaryContainer = IndigoSuave,
    onPrimaryContainer = Color(0xFF1E1B4B),
    secondary = Color(0xFF4D7C0F),
    onSecondary = Color.White,
    secondaryContainer = Lima,
    onSecondaryContainer = Color(0xFF1A2E05),
    background = Color(0xFFF8FAFC),
    surface = Color(0xFFFFFFFF)
)

private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFFB4C0FF),
    onPrimary = Color(0xFF1E1B4B),
    primaryContainer = Color(0xFF312E81),
    onPrimaryContainer = Color(0xFFE0E7FF),
    secondary = Color(0xFFC3E88D),
    onSecondary = Color(0xFF1A2E05),
    background = Color(0xFF0B1020),
    surface = Color(0xFF121A2E)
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
