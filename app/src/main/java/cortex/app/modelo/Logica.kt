package cortex.app.modelo

import java.util.Locale

// Funciones sencillas sin Android, para poder probarlas con JUnit.

/** Cada respuesta vale de 0 (Nunca) a 3 (Siempre). Suma <=5 Bajo, 6..10 Medio, >=11 Alto. */
fun calcularNivel(respuestas: List<Int>): NivelDependencia {
    val suma = respuestas.sum()
    return when {
        suma <= 5 -> NivelDependencia.BAJO
        suma <= 10 -> NivelDependencia.MEDIO
        else -> NivelDependencia.ALTO
    }
}

/** El formulario es válido con nombre no vacío y las 5 preguntas respondidas. */
fun formularioValido(nombre: String, respuestas: List<Int?>): Boolean {
    return nombre.isNotBlank() && respuestas.size == 5 && respuestas.all { it != null }
}

/** 100 puntos, menos 15 por pista y 10 por intento de pegar. Nunca baja de 0. */
fun calcularIndiceAutonomia(r: Resultado): Int {
    val puntos = 100 - 15 * r.pistasUsadas - 10 * r.pegadosIntentados
    return puntos.coerceIn(0, 100)
}

/** Media de los índices de todos los resultados. Sin resultados vale 0. */
fun indiceMedio(resultados: List<Resultado>): Int {
    if (resultados.isEmpty()) return 0
    return resultados.sumOf { calcularIndiceAutonomia(it) } / resultados.size
}

/** Convierte segundos a "mm:ss". Si es negativo devuelve "00:00". */
fun formatearTiempo(segundos: Int): String {
    val total = if (segundos < 0) 0 else segundos
    return String.format(Locale.US, "%02d:%02d", total / 60, total % 60)
}

/** Si en un solo cambio entran más de 1 carácter nuevo, lo tratamos como un pegado. */
fun esPegado(anterior: String, nuevo: String): Boolean {
    return nuevo.length - anterior.length > 1
}
