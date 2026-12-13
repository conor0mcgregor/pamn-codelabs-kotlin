package es.ulpgc.pamn.listatareas.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Teal = Color(0xFF00796B)
private val TealSuave = Color(0xFFCCE9E4)
private val Naranja = Color(0xFFE76F51)

private val EsquemaClaro = lightColorScheme(
    primary = Teal,
    onPrimary = Color.White,
    primaryContainer = TealSuave,
    onPrimaryContainer = Color(0xFF00201C),
    secondary = Naranja,
    onSecondary = Color.White,
    background = Color(0xFFF6FAF9),
    surface = Color(0xFFFFFFFF)
)

private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFF80CBC4),
    onPrimary = Color(0xFF00332E),
    primaryContainer = Color(0xFF004D45),
    onPrimaryContainer = Color(0xFFB2DFDB),
    secondary = Color(0xFFFFB4A2),
    onSecondary = Color(0xFF5D1D0F),
    background = Color(0xFF0A1211),
    surface = Color(0xFF111A19)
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
