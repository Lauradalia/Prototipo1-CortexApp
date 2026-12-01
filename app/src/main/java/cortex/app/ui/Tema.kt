package cortex.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Tema "apagón": fondo casi negro y acento verde
private val ColoresOscuros = darkColorScheme(
    primary = Color(0xFF39FF88),
    onPrimary = Color.Black,
    background = Color(0xFF0D0F0E),
    onBackground = Color(0xFFE6E6E6),
    surface = Color(0xFF0D0F0E),
    onSurface = Color(0xFFE6E6E6)
)

private val ColoresClaros = lightColorScheme(
    primary = Color(0xFF1B8A4B),
    onPrimary = Color.White
)

@Composable
fun CortexTheme(modoOscuro: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (modoOscuro) ColoresOscuros else ColoresClaros,
        content = content
    )
}
