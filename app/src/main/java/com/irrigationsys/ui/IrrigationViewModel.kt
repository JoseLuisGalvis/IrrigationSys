package com.irrigationsys.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.irrigationsys.data.IrrigationState
import kotlinx.coroutines.flow.StateFlow

class IrrigationViewModel : ViewModel() {

    // ACUMULADOR DE CARGA: El capacitor que guarda el estado actual.
    // 1. Declaración explícita del tipo en el acumulador (Private)
    private val _state = MutableStateFlow<IrrigationState>(IrrigationState())

    // 2. El flujo público también debe heredar ese tipo correctamente
    val state: StateFlow<IrrigationState> = _state.asStateFlow()

    /**
     * EVENTO (Imperativo): La entrada del mundo real.
     * Captura el pulso del sensor o la acción del usuario.
     */
    fun onSensorTriggered(newHumidity: Float) {
        viewModelScope.launch {
            // 1. Iniciamos procesamiento
            _state.update { it.copy(isProcessing = true, message = "Analizando humedad...") }

            delay(1000) // Simulamos tiempo de cómputo del "Transformador"

            /**
             * LÓGICA (Procesamiento): La "Válvula" decide.
             * Usamos funciones puras y expresiones (if como expresión).
             */
            val shouldOpen = newHumidity < 0.3f
            val statusMessage = if (shouldOpen) "¡Humedad baja!\n Abriendo riego..." else "Humedad estable.\nCerrando riego"

            /**
             * TRANSICIÓN DE ESTADO: Actualizamos el acumulador.
             * No modificamos el estado anterior, creamos uno nuevo (Inmutabilidad).
             */
            _state.update {
                it.copy(
                    humidity = newHumidity,
                    isValveOpen = shouldOpen,
                    message = statusMessage,
                    isProcessing = false
                )
            }
        }
    }
}