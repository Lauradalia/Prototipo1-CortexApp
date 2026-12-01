package cortex.app.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cortex.app.CortexViewModel

@Composable
fun AcercaDeScreen(vm: CortexViewModel, navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Acerca de CÓRTEX", style = MaterialTheme.typography.headlineMedium)
        Text(
            "CÓRTEX es una app de rehabilitación cognitiva anti-IA. Herramientas como ChatGPT o " +
                "Copilot resuelven problemas en segundos, y muchos programadores están perdiendo la " +
                "capacidad de enfrentarse solos a un problema difícil."
        )
        Text("Cómo funciona", style = MaterialTheme.typography.titleMedium)
        Text("1. Diagnóstico: detecta cuánto dependes de la IA.")
        Text("2. Sala de Apagón: problemas reales sin copiar y pegar y con pistas que te hacen pensar, no con la solución.")
        Text("3. Informe de autonomía: un registro de cómo resuelves los problemas por ti mismo.")
        Text(
            "CÓRTEX está diseñada para volverse innecesaria: su éxito es que pienses mejor sin ella.",
            style = MaterialTheme.typography.bodyLarge
        )
        Text("Prototipo 1", style = MaterialTheme.typography.labelMedium)
    }
}
