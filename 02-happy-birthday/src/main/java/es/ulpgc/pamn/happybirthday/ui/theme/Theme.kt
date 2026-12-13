package es.ulpgc.pamn.happybirthday.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Verde = Color(0xFF1B7F5A)
private val VerdeSuave = Color(0xFFCDEBDD)
private val Coral = Color(0xFFE4572E)

private val EsquemaClaro = lightColorScheme(
    primary = Verde,
    onPrimary = Color.White,
    primaryContainer = VerdeSuave,
    onPrimaryContainer = Color(0xFF00210F),
    secondary = Coral,
    onSecondary = Color.White,
    background = Color(0xFFF7FBF8),
    surface = Color(0xFFF7FBF8)
)

private val EsquemaOscuro = darkColorScheme(
    primary = Color(0xFF8FD9B8),
    onPrimary = Color(0xFF003824),
    primaryContainer = Color(0xFF005135),
    onPrimaryContainer = Color(0xFFA9F2D0),
    secondary = Color(0xFFFFB59E),
    onSecondary = Color(0xFF5A1800),
    background = Color(0xFF0E1512),
    surface = Color(0xFF0E1512)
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
