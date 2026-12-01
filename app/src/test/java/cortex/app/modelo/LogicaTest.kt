package cortex.app.modelo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LogicaTest {

    // ---------- calcularNivel ----------
    @Test
    fun calcularNivel_todoCero_esBajo() {
        assertEquals(NivelDependencia.BAJO, calcularNivel(listOf(0, 0, 0, 0, 0)))
    }

    @Test
    fun calcularNivel_cinco_esBajo() {
        assertEquals(NivelDependencia.BAJO, calcularNivel(listOf(1, 1, 1, 1, 1)))
    }

    @Test
    fun calcularNivel_seis_esMedio() {
        assertEquals(NivelDependencia.MEDIO, calcularNivel(listOf(2, 1, 1, 1, 1)))
    }

    @Test
    fun calcularNivel_diez_esMedio() {
        assertEquals(NivelDependencia.MEDIO, calcularNivel(listOf(2, 2, 2, 2, 2)))
    }

    @Test
    fun calcularNivel_once_esAlto() {
        assertEquals(NivelDependencia.ALTO, calcularNivel(listOf(3, 2, 2, 2, 2)))
    }

    @Test
    fun calcularNivel_vacia_esBajo() {
        assertEquals(NivelDependencia.BAJO, calcularNivel(emptyList()))
    }

    // ---------- formularioValido ----------
    @Test
    fun formularioValido_nombreEnBlanco_false() {
        assertFalse(formularioValido("   ", listOf(0, 1, 2, 3, 0)))
    }

    @Test
    fun formularioValido_faltaRespuesta_false() {
        assertFalse(formularioValido("Ana", listOf(0, 1, null, 3, 0)))
    }

    @Test
    fun formularioValido_completo_true() {
        assertTrue(formularioValido("Ana", listOf(0, 1, 2, 3, 0)))
    }

    // ---------- índice de autonomía ----------
    private fun resultado(pistas: Int, pegados: Int) =
        Resultado(problemaId = 1, titulo = "Prueba", segundos = 60, pistasUsadas = pistas, pegadosIntentados = pegados)

    @Test
    fun indice_sinAyuda_100() {
        assertEquals(100, calcularIndiceAutonomia(resultado(0, 0)))
    }

    @Test
    fun indice_tresPistas_55() {
        assertEquals(55, calcularIndiceAutonomia(resultado(3, 0)))
    }

    @Test
    fun indice_nuncaNegativo() {
        assertEquals(0, calcularIndiceAutonomia(resultado(5, 5)))
    }

    @Test
    fun indiceMedio_vacio_0() {
        assertEquals(0, indiceMedio(emptyList()))
    }

    @Test
    fun indiceMedio_dosResultados() {
        // 100 y 50 -> media 75
        val lista = listOf(resultado(0, 0), resultado(0, 5))
        assertEquals(75, indiceMedio(lista))
    }

    // ---------- formatearTiempo ----------
    @Test
    fun formatearTiempo_65_es_0105() {
        assertEquals("01:05", formatearTiempo(65))
    }

    @Test
    fun formatearTiempo_3600_es_6000() {
        assertEquals("60:00", formatearTiempo(3600))
    }

    @Test
    fun formatearTiempo_negativo_es_0000() {
        assertEquals("00:00", formatearTiempo(-5))
    }

    // ---------- esPegado ----------
    @Test
    fun esPegado_unaLetra_false() {
        assertFalse(esPegado("ab", "abc"))
    }

    @Test
    fun esPegado_borrar_false() {
        assertFalse(esPegado("abcdef", "abc"))
    }

    @Test
    fun esPegado_variasLetras_true() {
        assertTrue(esPegado("ab", "abcdef"))
    }

    @Test
    fun esPegado_dosLetras_true() {
        assertTrue(esPegado("ab", "abcd"))
    }
}
