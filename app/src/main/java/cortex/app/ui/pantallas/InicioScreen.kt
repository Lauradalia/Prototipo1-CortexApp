package cortex.app.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cortex.app.CortexViewModel
import cortex.app.ui.Rutas

@Composable
fun InicioScreen(vm: CortexViewModel, navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = if (vm.nombre.isBlank()) "Bienvenido" else "Hola, ${vm.nombre}",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            "CÓRTEX es un gimnasio mental para programadores: entrena tu forma de pensar " +
                "y resolver problemas sin ayuda de la IA."
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Tu nivel de dependencia de la IA", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = vm.nivel?.etiqueta ?: "Aún sin diagnóstico",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        Button(onClick = { navController.navigate(Rutas.DIAGNOSTICO) }) {
            Text("Hacer diagnóstico")
        }
    }
}
