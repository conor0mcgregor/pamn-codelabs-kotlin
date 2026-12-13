package es.ulpgc.pamn.arquitectura.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Morado = Color(0xFF6A1B9A)
private val MoradoSuave = Color(0xFFF0DBFA)
private val Menta = Color(0xFF2E7D32)

private val EsquemaClaro = lightColorScheme(
    primary = Morado,
    onPrimary = Color.White,
    primaryContainer = MoradoSuave,
    onPrimaryContainer = Color(0xFF2B0A3D),
    secondary = Menta,
    onSecondary = Color.White,
    background = Color(0xFFFBF8FE),
    surface = Color(0xFFFFFFFF)
)

private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFFD9B3F5),
    onPrimary = Color(0xFF3B0A57),
    primaryContainer = Color(0xFF531E73),
    onPrimaryContainer = Color(0xFFF0DBFA),
    secondary = Color(0xFF9BD79F),
    onSecondary = Color(0xFF00390D),
    background = Color(0xFF130D18),
    surface = Color(0xFF1B1421)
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
