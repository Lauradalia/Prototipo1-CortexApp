package cortex.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cortex.app.CortexViewModel
import cortex.app.ui.pantallas.AcercaDeScreen
import cortex.app.ui.pantallas.AjustesScreen
import cortex.app.ui.pantallas.DiagnosticoScreen
import cortex.app.ui.pantallas.EntrenarScreen
import cortex.app.ui.pantallas.InformeScreen
import cortex.app.ui.pantallas.InicioScreen
import cortex.app.ui.pantallas.SalaApagonScreen
import kotlinx.coroutines.launch

/** Nombres de todas las pantallas (rutas de navegación). */
object Rutas {
    const val INICIO = "inicio"
    const val DIAGNOSTICO = "diagnostico"
    const val ENTRENAR = "entrenar"
    const val SALA = "sala/{id}"
    const val INFORME = "informe"
    const val AJUSTES = "ajustes"
    const val ACERCA = "acerca"

    fun sala(id: Int) = "sala/$id"
}

// Un botón del menú inferior
private class ItemBarra(val ruta: String, val texto: String, val icono: ImageVector)

private val itemsBarra = listOf(
    ItemBarra(Rutas.INICIO, "Inicio", Icons.Default.Home),
    ItemBarra(Rutas.ENTRENAR, "Entrenar", Icons.Default.Edit),
    ItemBarra(Rutas.INFORME, "Informe", Icons.Default.Star)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CortexApp(vm: CortexViewModel) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val rutaActual = navController.currentBackStackEntryAsState().value?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Menú",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )
                ItemLateral("Ajustes", Icons.Default.Settings, rutaActual == Rutas.AJUSTES) {
                    scope.launch { drawerState.close() }
                    navController.navigate(Rutas.AJUSTES) { launchSingleTop = true }
                }
                ItemLateral("Acerca de", Icons.Default.Info, rutaActual == Rutas.ACERCA) {
                    scope.launch { drawerState.close() }
                    navController.navigate(Rutas.ACERCA) { launchSingleTop = true }
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("CÓRTEX") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                        }
                    }
                )
            },
            bottomBar = {
                // En la Sala de Apagón no se muestra, para no distraer
                if (rutaActual != Rutas.SALA) {
                    BarraInferior(navController, rutaActual)
                }
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = Rutas.INICIO,
                modifier = Modifier.padding(padding)
            ) {
                composable(Rutas.INICIO) { InicioScreen(vm, navController) }
                composable(Rutas.DIAGNOSTICO) { DiagnosticoScreen(vm, navController) }
                composable(Rutas.ENTRENAR) { EntrenarScreen(vm, navController) }
                composable(
                    route = Rutas.SALA,
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { entrada ->
                    val id = entrada.arguments?.getInt("id") ?: 0
                    SalaApagonScreen(vm, navController, id)
                }
                composable(Rutas.INFORME) { InformeScreen(vm, navController) }
                composable(Rutas.AJUSTES) { AjustesScreen(vm, navController) }
                composable(Rutas.ACERCA) { AcercaDeScreen(vm, navController) }
            }
        }
    }
}

@Composable
private fun ItemLateral(texto: String, icono: ImageVector, seleccionado: Boolean, alPulsar: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(texto) },
        icon = { Icon(icono, contentDescription = null) },
        selected = seleccionado,
        onClick = alPulsar,
        modifier = Modifier.padding(horizontal = 12.dp)
    )
}

@Composable
private fun BarraInferior(navController: NavHostController, rutaActual: String?) {
    NavigationBar {
        itemsBarra.forEach { item ->
            NavigationBarItem(
                selected = rutaActual == item.ruta,
                onClick = {
                    navController.navigate(item.ruta) {
                        popUpTo(navController.graph.findStartDestination().id)
                        launchSingleTop = true
                    }
                },
                icon = { Icon(item.icono, contentDescription = null) },
                label = { Text(item.texto) }
            )
        }
    }
}
