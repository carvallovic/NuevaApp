package com.example.nuevaapp

import com.example.nuevaapp.model.Medicion
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas unitarias locales para validar las reglas de negocio de las mediciones de Induztek.
 */
class MedicionValidationTest {

    @Test
    fun validarMedicion_conDatosValidos_retornaTrue() {
        val medicion = Medicion(
            equipoId = 1,
            valor = 100.0,
            unidad = "Watts",
            fecha = "17/11/2026 14:35 hrs.",
            fotoUri = "content://media/external/images/media/123",
            usuarioId = 4,
            tecnicoNombre = "Técnico Duoc"
        )

        val esValida = medicion.equipoId > 0 && medicion.valor > 0.0 && medicion.fotoUri.isNotBlank()
        assertTrue("La medición debería ser válida", esValida)
    }

    @Test
    fun validarMedicion_sinFoto_retornaFalse() {
        val medicion = Medicion(
            equipoId = 1,
            valor = 100.0,
            unidad = "Watts",
            fecha = "17/11/2026 14:35 hrs.",
            fotoUri = "", // Sin foto obligatoria
            usuarioId = 4,
            tecnicoNombre = "Técnico Duoc"
        )

        val esValida = medicion.equipoId > 0 && medicion.valor > 0.0 && medicion.fotoUri.isNotBlank()
        assertFalse("La medición sin foto no debería ser válida", esValida)
    }

    @Test
    fun validarMedicion_conValorNegativo_retornaFalse() {
        val medicion = Medicion(
            equipoId = 1,
            valor = -10.0, // Valor inválido
            unidad = "Watts",
            fecha = "17/11/2026 14:35 hrs.",
            fotoUri = "content://media/external/images/media/123",
            usuarioId = 4,
            tecnicoNombre = "Técnico Duoc"
        )

        val esValida = medicion.equipoId > 0 && medicion.valor > 0.0 && medicion.fotoUri.isNotBlank()
        assertFalse("La medición con valor negativo no debería ser válida", esValida)
    }
}
