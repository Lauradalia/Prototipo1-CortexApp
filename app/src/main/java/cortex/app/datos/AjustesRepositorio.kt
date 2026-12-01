package cortex.app.datos

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import cortex.app.modelo.Lenguaje
import cortex.app.modelo.NivelDependencia
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// DataStore: guarda las preferencias de la app en el móvil (tema, nombre, lenguaje, nivel).
private val Context.dataStore by preferencesDataStore(name = "ajustes")

class AjustesRepositorio(context: Context) {

    private val almacen = context.applicationContext.dataStore

    private val claveModoOscuro = booleanPreferencesKey("modo_oscuro")
    private val claveNombre = stringPreferencesKey("nombre")
    private val claveLenguaje = stringPreferencesKey("lenguaje")
    private val claveNivel = stringPreferencesKey("nivel")

    // Por defecto: modo oscuro activado
    val modoOscuro: Flow<Boolean> = almacen.data.map { it[claveModoOscuro] ?: true }

    val nombre: Flow<String> = almacen.data.map { it[claveNombre] ?: "" }

    val lenguaje: Flow<Lenguaje?> = almacen.data.map { prefs ->
        Lenguaje.entries.firstOrNull { it.name == prefs[claveLenguaje] }
    }

    val nivel: Flow<NivelDependencia?> = almacen.data.map { prefs ->
        NivelDependencia.entries.firstOrNull { it.name == prefs[claveNivel] }
    }

    suspend fun guardarModoOscuro(valor: Boolean) {
        almacen.edit { it[claveModoOscuro] = valor }
    }

    suspend fun guardarPerfil(nombre: String, lenguaje: Lenguaje) {
        almacen.edit {
            it[claveNombre] = nombre
            it[claveLenguaje] = lenguaje.name
        }
    }

    suspend fun guardarNivel(nivel: NivelDependencia) {
        almacen.edit { it[claveNivel] = nivel.name }
    }
}
