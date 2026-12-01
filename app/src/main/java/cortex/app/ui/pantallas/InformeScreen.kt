package cortex.app.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cortex.app.CortexViewModel
import cortex.app.modelo.calcularIndiceAutonomia
import cortex.app.modelo.formatearTiempo
import cortex.app.modelo.indiceMedio

@Composable
fun InformeScreen(vm: CortexViewModel, navController: NavHostController) {
    val resultados = vm.resultados

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Informe de autonomía", style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "Índice de autonomía: ${indiceMedio(resultados)}",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        if (resultados.isEmpty()) {
            Text("Aún no hay resultados")
        } else {
            resultados.forEach { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(r.titulo, style = MaterialTheme.typography.titleMedium)
                        Text("Tiempo: ${formatearTiempo(r.segundos)}")
                        Text("Pistas usadas: ${r.pistasUsadas}")
                        Text("Intentos de pegar: ${r.pegadosIntentados}")
                        Text("Autonomía: ${calcularIndiceAutonomia(r)}/100")
                    }
                }
            }
        }
    }
}
