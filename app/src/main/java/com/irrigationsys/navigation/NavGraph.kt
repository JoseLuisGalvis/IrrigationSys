package com.irrigationsys.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.irrigationsys.ui.HomeScreen
import com.irrigationsys.ui.TutorialScreen
import com.irrigationsys.ui.IrrigationScreen
import com.irrigationsys.ui.IrrigationViewModel

@Composable
fun NavGraph(viewModel: IrrigationViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // Pantalla inicial (3 segundos)
        composable("home") {
            HomeScreen(onTimeout = {
                navController.navigate("tutorial") {
                    popUpTo("home") { inclusive = true }
                }
            })
        }

        // Nueva pantalla de tutorial
        composable("tutorial") {
            TutorialScreen(
                onTutorialComplete = {
                    navController.navigate("irrigation")
                }
            )
        }

        // Pantalla principal (ahora con botón back)
        composable("irrigation") {
            IrrigationScreen(
                viewModel = viewModel,
                onBackToTutorial = {
                    navController.navigate("tutorial")
                }
            )
        }
    }
}