package cortex.app.modelo

data class Problema(
    val id: Int,
    val titulo: String,
    val enunciado: String,
    val pistas: List<String>
)

// Los 3 retos son iguales para todos los lenguajes; solo cambia el nombre del lenguaje en el enunciado.
private class Reto(
    val titulo: String,
    val enunciado: (String) -> String,
    val pistas: List<String>
)

private val retos = listOf(
    Reto(
        titulo = "Invertir un texto",
        enunciado = { len ->
            "Escribe en $len una función que reciba un texto y devuelva ese mismo texto al revés. " +
                "Ejemplo: \"hola\" -> \"aloh\". No uses ninguna función que ya invierta textos."
        },
        pistas = listOf(
            "¿En qué posición está el último carácter del texto? ¿Y el primero?",
            "¿Qué pasaría si recorres el texto desde el final hasta el principio?",
            "Necesitas un resultado que vayas construyendo carácter a carácter. ¿Con qué lo inicias?"
        )
    ),
    Reto(
        titulo = "Detectar un palíndromo",
        enunciado = { len ->
            "Escribe en $len una función que diga si un texto es un palíndromo (se lee igual al derecho " +
                "y al revés). Ejemplo: \"radar\" -> sí, \"hola\" -> no. Ignora mayúsculas y minúsculas."
        },
        pistas = listOf(
            "Un palíndromo cumple que el primer carácter es igual al último. ¿Y el segundo?",
            "¿Puedes comparar solo la mitad del texto con la otra mitad?",
            "Antes de comparar, ¿cómo conviertes todo el texto a minúsculas?"
        )
    ),
    Reto(
        titulo = "FizzBuzz",
        enunciado = { len ->
            "Escribe en $len un programa que muestre los números del 1 al N. Si el número es múltiplo " +
                "de 3 muestra \"Fizz\", si lo es de 5 muestra \"Buzz\", y si lo es de ambos \"FizzBuzz\"."
        },
        pistas = listOf(
            "¿Cómo sabes si un número es múltiplo de otro? Piensa en el resto de la división.",
            "¿Qué caso debes comprobar primero para que no se pise con los otros?",
            "Necesitas un bucle que recorra del 1 a N y una decisión con 4 posibles salidas."
        )
    )
)

// Orden fijo: primero los 3 de Java (ids 1-3), luego Kotlin (4-6) y C++ (7-9).
private val todosLosProblemas: List<Problema> =
    Lenguaje.entries.flatMapIndexed { numLenguaje, lenguaje ->
        retos.mapIndexed { numReto, reto ->
            Problema(
                id = numLenguaje * 3 + numReto + 1,
                titulo = reto.titulo,
                enunciado = reto.enunciado(lenguaje.nombre),
                pistas = reto.pistas
            )
        }
    }

/** Devuelve los 3 problemas del lenguaje elegido. */
fun problemasPorLenguaje(lenguaje: Lenguaje): List<Problema> {
    val inicio = lenguaje.ordinal * 3
    return todosLosProblemas.subList(inicio, inicio + 3)
}

/** Busca un problema por su id; null si no existe. */
fun buscarProblema(id: Int): Problema? {
    return todosLosProblemas.firstOrNull { it.id == id }
}
