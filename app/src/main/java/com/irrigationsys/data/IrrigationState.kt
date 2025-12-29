package com.irrigationsys.data

/**
 * ESTADO (State): La "Foto" del sistema.
 * Representa la realidad en un momento exacto.
 */
data class IrrigationState(
    val humidity: Float = 0.5f,        // Nivel de humedad (0.0 a 1.0)
    val isValveOpen: Boolean = false,  // Posición de la válvula
    val message: String = "Sistema listo",
    val isProcessing: Boolean = false  // Indica si la lógica está trabajando
)