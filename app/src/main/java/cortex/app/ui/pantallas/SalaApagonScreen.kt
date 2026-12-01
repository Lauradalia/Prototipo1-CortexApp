package cortex.app.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cortex.app.CortexViewModel
import cortex.app.modelo.Resultado
import cortex.app.modelo.buscarProblema
import cortex.app.modelo.esPegado
import cortex.app.modelo.formatearTiempo
import cortex.app.ui.Rutas
import kotlinx.coroutines.delay

@Composable
fun SalaApagonScreen(vm: CortexViewModel, navController: NavHostController, problemaId: Int) {
    val problema = buscarProblema(problemaId)
    if (problema == null) {
        Text("Problema no encontrado", modifier = Modifier.padding(16.dp))
        return
    }

    // rememberSaveable: el cronómetro y el texto sobreviven a girar la pantalla
    var texto by rememberSaveable { mutableStateOf("") }
    var segundos by rememberSaveable { mutableStateOf(0) }
    var pistasVistas by rememberSaveable { mutableStateOf(0) }
    var pegados by rememberSaveable { mutableStateOf(0) }
    var avisoPegar by rememberSaveable { mutableStateOf(false) }

    // Cronómetro: suma 1 segundo cada segundo mientras la pantalla está abierta
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            segundos++
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(problema.titulo, style = MaterialTheme.typography.headlineSmall)
            Text(formatearTiempo(segundos), style = MaterialTheme.typography.headlineSmall)
        }
        Text(problema.enunciado)

        OutlinedTextField(
            value = texto,
            onValueChange = { nuevo ->
                if (esPegado(texto, nuevo)) {
                    // Pegado detectado: no se acepta el cambio y se cuenta el intento
                    pegados++
                    avisoPegar = true
                } else {
                    texto = nuevo
                }
            },
            label = { Text("Tu código") },
            textStyle = TextStyle(fontFamily = FontFamily.Monospace),
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        )
        if (avisoPegar) {
            Text(
                "Pegar está bloqueado en la Sala de Apagón. Escríbelo tú.",
                color = MaterialTheme.colorScheme.error
            )
        }

        // Pistas socráticas: se desbloquean de una en una
        for (i in 0 until pistasVistas) {
            Text("Pista ${i + 1}: ${problema.pistas[i]}")
        }
        OutlinedButton(
            enabled = pistasVistas < problema.pistas.size,
            onClick = { pistasVistas++ }
        ) {
            Text("Necesito una pista ($pistasVistas/${problema.pistas.size})")
        }

        Button(
            enabled = texto.isNotBlank(),
            onClick = {
                vm.registrarResultado(
                    Resultado(
                        problemaId = problema.id,
                        titulo = problema.titulo,
                        segundos = segundos,
                        pistasUsadas = pistasVistas,
                        pegadosIntentados = pegados
                    )
                )
                navController.navigate(Rutas.INFORME) {
                    popUpTo(Rutas.ENTRENAR)
                }
            }
        ) {
            Text("He terminado")
        }
    }
}
