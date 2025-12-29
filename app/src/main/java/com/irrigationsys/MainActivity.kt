package com.irrigationsys

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.irrigationsys.ui.theme.IrrigationSysTheme
import com.irrigationsys.ui.IrrigationViewModel
// IMPORTANTE: Asegúrate de importar tu NavGraph
import com.irrigationsys.navigation.NavGraph

class MainActivity : ComponentActivity() {

    private val irrigationViewModel: IrrigationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            IrrigationSysTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Llamamos al NavGraph, que es el "director de orquesta" de las vistas.
                    NavGraph(
                        viewModel = irrigationViewModel,
                        // El modificador con padding se pasa aquí si quieres que afecte a todas las pantallas
                    )
                }
            }
        }
    }
}