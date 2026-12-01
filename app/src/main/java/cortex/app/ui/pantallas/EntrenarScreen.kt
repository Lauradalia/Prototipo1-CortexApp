package cortex.app.ui.pantallas

import androidx.compose.foundation.clickable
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
import cortex.app.modelo.problemasPorLenguaje
import cortex.app.ui.Rutas

@Composable
fun EntrenarScreen(vm: CortexViewModel, navController: NavHostController) {
    val lenguaje = vm.lenguaje

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (lenguaje == null) {
            // Aún no ha hecho el diagnóstico, así que no sabemos su lenguaje
            Text("Primero haz el diagnóstico", style = MaterialTheme.typography.headlineSmall)
            Text("Necesitamos saber tu lenguaje favorito para elegir los problemas.")
            Button(onClick = { navController.navigate(Rutas.DIAGNOSTICO) }) {
                Text("Ir al diagnóstico")
            }
        } else {
            Text("Elige un problema (${lenguaje.nombre})", style = MaterialTheme.typography.headlineSmall)
            problemasPorLenguaje(lenguaje).forEach { problema ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate(Rutas.sala(problema.id)) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(problema.titulo, style = MaterialTheme.typography.titleMedium)
                        Text("Toca para entrar en la Sala de Apagón")
                    }
                }
            }
        }
    }
}
