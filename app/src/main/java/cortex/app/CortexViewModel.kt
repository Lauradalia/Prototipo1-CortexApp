package cortex.app

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cortex.app.datos.AjustesRepositorio
import cortex.app.modelo.Lenguaje
import cortex.app.modelo.NivelDependencia
import cortex.app.modelo.Resultado
import cortex.app.modelo.calcularNivel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** Un único ViewModel compartido por todas las pantallas. */
class CortexViewModel(app: Application) : AndroidViewModel(app) {

    private val repositorio = AjustesRepositorio(app)

    // Estado que las pantallas leen (Compose se redibuja solo al cambiar)
    var modoOscuro by mutableStateOf(true)
        private set
    var nombre by mutableStateOf("")
        private set
    var lenguaje by mutableStateOf<Lenguaje?>(null)
        private set
    var nivel by mutableStateOf<NivelDependencia?>(null)
        private set

    // Los resultados solo viven mientras la app está abierta
    val resultados = mutableStateListOf<Resultado>()

    init {
        // Al arrancar, leemos lo que se guardó la última vez
        viewModelScope.launch {
            modoOscuro = repositorio.modoOscuro.first()
            nombre = repositorio.nombre.first()
            lenguaje = repositorio.lenguaje.first()
            nivel = repositorio.nivel.first()
        }
    }

    fun completarDiagnostico(nombre: String, lenguaje: Lenguaje, respuestas: List<Int>) {
        val nuevoNivel = calcularNivel(respuestas)
        this.nombre = nombre
        this.lenguaje = lenguaje
        this.nivel = nuevoNivel
        viewModelScope.launch {
            repositorio.guardarPerfil(nombre, lenguaje)
            repositorio.guardarNivel(nuevoNivel)
        }
    }

    fun cambiarModoOscuro(valor: Boolean) {
        modoOscuro = valor
        viewModelScope.launch { repositorio.guardarModoOscuro(valor) }
    }

    fun guardarPerfil(nombre: String, lenguaje: Lenguaje) {
        this.nombre = nombre
        this.lenguaje = lenguaje
        viewModelScope.launch { repositorio.guardarPerfil(nombre, lenguaje) }
    }

    fun registrarResultado(resultado: Resultado) {
        resultados.add(resultado)
    }
}
