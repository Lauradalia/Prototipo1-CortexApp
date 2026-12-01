package cortex.app.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import cortex.app.CortexViewModel
import cortex.app.modelo.Lenguaje

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AjustesScreen(vm: CortexViewModel, navController: NavHostController) {
    var nombre by rememberSaveable { mutableStateOf(vm.nombre) }
    var lenguaje by rememberSaveable { mutableStateOf(vm.lenguaje) }
    var guardado by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Ajustes", style = MaterialTheme.typography.headlineMedium)

        // Preferencia de la app: tema oscuro / claro (se guarda con DataStore)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Modo oscuro")
            Switch(checked = vm.modoOscuro, onCheckedChange = { vm.cambiarModoOscuro(it) })
        }

        Text("Perfil", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                guardado = false
            },
            label = { Text("Tu nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Lenguaje.entries.forEach { opcion ->
                FilterChip(
                    selected = lenguaje == opcion,
                    onClick = {
                        lenguaje = opcion
                        guardado = false
                    },
                    label = { Text(opcion.nombre) }
                )
            }
        }
        Button(
            enabled = nombre.isNotBlank() && lenguaje != null,
            onClick = {
                val lenguajeElegido = lenguaje
                if (lenguajeElegido != null) {
                    vm.guardarPerfil(nombre.trim(), lenguajeElegido)
                    guardado = true
                }
            }
        ) {
            Text("Guardar perfil")
        }
        if (guardado) {
            Text("Perfil guardado", color = MaterialTheme.colorScheme.primary)
        }
    }
}
