package com.irrigationsys.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.irrigationsys.R
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(onTimeout: () -> Unit) {
    // LÓGICA REACTIVA: Después de 3 segundos, ejecutamos la navegación
    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Paradigma Híbrido Reactivo",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Evento → Lógica → Estado → UI",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Imagen desde res/drawable/reactivo.png
        Image(
            painter = painterResource(id = R.drawable.reactivo),
            contentDescription = "Diagrama Reactivo",
            modifier = Modifier.size(250.dp)
        )
    }
}