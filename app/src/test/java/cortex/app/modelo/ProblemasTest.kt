package cortex.app.modelo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProblemasTest {

    @Test
    fun cadaLenguaje_tiene3Problemas() {
        for (lenguaje in Lenguaje.entries) {
            assertEquals(3, problemasPorLenguaje(lenguaje).size)
        }
    }

    @Test
    fun cadaProblema_tiene3Pistas() {
        for (lenguaje in Lenguaje.entries) {
            for (problema in problemasPorLenguaje(lenguaje)) {
                assertEquals(3, problema.pistas.size)
            }
        }
    }

    @Test
    fun ids_sonUnicos() {
        val ids = Lenguaje.entries.flatMap { problemasPorLenguaje(it) }.map { it.id }
        assertEquals(9, ids.toSet().size)
        assertEquals((1..9).toList(), ids.sorted())
        // Java 1-3, Kotlin 4-6, C++ 7-9
        assertEquals(listOf(1, 2, 3), problemasPorLenguaje(Lenguaje.JAVA).map { it.id })
        assertEquals(listOf(4, 5, 6), problemasPorLenguaje(Lenguaje.KOTLIN).map { it.id })
        assertEquals(listOf(7, 8, 9), problemasPorLenguaje(Lenguaje.CPP).map { it.id })
    }

    @Test
    fun buscarProblema_idInexistente_null() {
        assertNull(buscarProblema(99))
    }

    @Test
    fun buscarProblema_existente_devuelveProblema() {
        assertNotNull(buscarProblema(1))
    }

    @Test
    fun textos_noVacios() {
        for (lenguaje in Lenguaje.entries) {
            for (problema in problemasPorLenguaje(lenguaje)) {
                assertTrue(problema.titulo.isNotBlank())
                assertTrue(problema.enunciado.isNotBlank())
                assertTrue(problema.pistas.all { it.isNotBlank() })
            }
        }
    }
}
