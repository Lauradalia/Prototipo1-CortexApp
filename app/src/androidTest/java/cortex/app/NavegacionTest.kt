package cortex.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

// Tests de interfaz: necesitan un emulador o un móvil conectado.
// Importante: se escribieron pensando en una instalación limpia (sin diagnóstico hecho).
// Si ya hiciste el diagnóstico en ese dispositivo, desinstala la app antes de ejecutarlos.
class NavegacionTest {

    @get:Rule
    val regla = createAndroidComposeRule<MainActivity>()

    @Test
    fun barraInferior_muestraTresBotones() {
        regla.onNodeWithText("Inicio").assertIsDisplayed()
        regla.onNodeWithText("Entrenar").assertIsDisplayed()
        regla.onNodeWithText("Informe").assertIsDisplayed()
    }

    @Test
    fun entrenar_sinDiagnostico_muestraAviso() {
        regla.onNodeWithText("Entrenar").performClick()
        regla.onNodeWithText("Primero haz el diagnóstico").assertIsDisplayed()
    }

    @Test
    fun informe_vacio_muestraMensaje() {
        regla.onNodeWithText("Informe").performClick()
        regla.onNodeWithText("Aún no hay resultados").assertIsDisplayed()
    }
}
