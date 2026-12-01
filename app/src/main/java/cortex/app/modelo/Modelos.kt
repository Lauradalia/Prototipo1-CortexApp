package cortex.app.modelo

/** Lenguaje de programación que elige el usuario en el diagnóstico. */
enum class Lenguaje(val nombre: String) {
    JAVA("Java"),
    KOTLIN("Kotlin"),
    CPP("C++")
}

/** Resultado del diagnóstico: cuánto depende el usuario de la IA. */
enum class NivelDependencia(val etiqueta: String) {
    BAJO("Bajo"),
    MEDIO("Medio"),
    ALTO("Alto")
}

/** Lo que se guarda cada vez que el usuario termina un problema en la Sala de Apagón. */
data class Resultado(
    val problemaId: Int,
    val titulo: String,
    val segundos: Int,
    val pistasUsadas: Int,
    val pegadosIntentados: Int
)
