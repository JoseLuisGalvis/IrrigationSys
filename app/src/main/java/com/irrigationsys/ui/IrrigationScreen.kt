package com.irrigationsys.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.irrigationsys.data.IrrigationState

@Composable
fun IrrigationScreen(
    viewModel: IrrigationViewModel,
    onBackToTutorial: () -> Unit, // ← NUEVO PARÁMETRO
    modifier: Modifier = Modifier
) {
    val uiState: IrrigationState by viewModel.state.collectAsState(initial = IrrigationState())

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top // ← Cambiado para acomodar el botón arriba
    ) {
        // ═══════════════════════════════════════════════════
        // NUEVO: Botón Back al Tutorial
        // ═══════════════════════════════════════════════════
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            TextButton(
                onClick = onBackToTutorial,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver al tutorial"
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ver Tutorial")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ═══════════════════════════════════════════════════
        // Contenido Original (sin cambios)
        // ═══════════════════════════════════════════════════
        Text(
            text = "SISTEMA REACTIVO HÍBRIDO",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(32.dp))

        // INTERFAZ (UI): Reflejo de la "Humedad" con Círculo
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { uiState.humidity },
                modifier = Modifier.size(180.dp),
                color = if (uiState.humidity < 0.3f) Color.Red else Color.Cyan,
                strokeWidth = 8.dp,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )

            Text(
                text = "Humedad: ${(uiState.humidity * 100).toInt()}%",
                style = MaterialTheme.typography.titleLarge,
                color = if (uiState.humidity < 0.3f) Color.Red else Color.Cyan,
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // INTERFAZ (UI): El "Aspersor" (Actuador visual)
        val colorAspersor = if (uiState.isValveOpen) Color.Blue else Color.Gray
        Surface(
            modifier = Modifier.size(100.dp),
            shape = MaterialTheme.shapes.medium,
            color = colorAspersor
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = if (uiState.isValveOpen) "🚿 RIEGO" else "🔇 OFF",
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = uiState.message, style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(48.dp))

        // ENTRADA (Eventos): Generadores de pulso
        Button(
            onClick = { viewModel.onSensorTriggered(0.15f) },
            enabled = !uiState.isProcessing
        ) {
            Text("Simular Sensor: TIERRA SECA")
        }

        Button(
            onClick = { viewModel.onSensorTriggered(0.80f) },
            enabled = !uiState.isProcessing
        ) {
            Text("Simular Sensor: TIERRA HÚMEDA")
        }
    }
}