package cortex.app.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cortex.app.CortexViewModel
import cortex.app.modelo.Lenguaje
import cortex.app.modelo.formularioValido

private val preguntas = listOf(
    "¿Con qué frecuencia pides a una IA que escriba código por ti?",
    "¿Pegas código generado por IA sin entenderlo del todo?",
    "¿Acudes a la IA antes de intentar resolver el problema tú mismo?",
    "¿Te cuesta empezar un problema si no tienes una IA a mano?",
    "¿Te sientes inseguro programando sin ayuda de la IA?"
)

// El valor de cada opción es su posición: 0, 1, 2 o 3
private val opciones = listOf("Nunca", "A veces", "A menudo", "Siempre")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiagnosticoScreen(vm: CortexViewModel, navController: NavHostController) {
    // rememberSaveable: no se pierde lo escrito al girar la pantalla
    var nombre by rememberSaveable { mutableStateOf(vm.nombre) }
    var lenguaje by rememberSaveable { mutableStateOf(vm.lenguaje) }
    var respuestas by rememberSaveable { mutableStateOf(List<Int?>(5) { null }) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Diagnóstico", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Tu nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Lenguaje favorito", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Lenguaje.entries.forEach { opcion ->
                FilterChip(
                    selected = lenguaje == opcion,
                    onClick = { lenguaje = opcion },
                    label = { Text(opcion.nombre) }
                )
            }
        }

        preguntas.forEachIndexed { numPregunta, pregunta ->
            Text(pregunta, style = MaterialTheme.typography.titleMedium)
            opciones.forEachIndexed { valor, textoOpcion ->
                val elegida = respuestas[numPregunta] == valor
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = elegida,
                            role = Role.RadioButton,
                            onClick = {
                                respuestas = respuestas.toMutableList().also { it[numPregunta] = valor }
                            }
                        ),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    RadioButton(selected = elegida, onClick = null)
                    Text(textoOpcion)
                }
            }
        }

        Button(
            enabled = formularioValido(nombre, respuestas) && lenguaje != null,
            onClick = {
                val lenguajeElegido = lenguaje
                if (lenguajeElegido != null) {
                    vm.completarDiagnostico(nombre.trim(), lenguajeElegido, respuestas.map { it ?: 0 })
                    navController.popBackStack()
                }
            }
        ) {
            Text("Terminar")
        }
    }
}
