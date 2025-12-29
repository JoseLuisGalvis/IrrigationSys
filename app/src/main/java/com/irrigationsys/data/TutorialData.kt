package com.irrigationsys.data

object TutorialData {
    val steps = listOf(
        TutorialStep(
            stepNumber = 1,
            title = "Evento: El Disparador",
            description = "Presiona el botón 'TIERRA SECA' para simular un sensor que detecta sequía. Este es el EVENTO que inicia todo el flujo reactivo.",
            highlightElement = "button_dry",
            icon = "🎯"
        ),
        TutorialStep(
            stepNumber = 2,
            title = "Lógica: El Procesador",
            description = "El sistema analiza la humedad y decide si debe abrir la válvula. Si humedad < 30%, se activa el riego. Esta es la LÓGICA del sistema.",
            highlightElement = "message",
            icon = "🔧"
        ),
        TutorialStep(
            stepNumber = 3,
            title = "Estado: La Foto",
            description = "El sistema actualiza su estado interno (humedad, válvula abierta/cerrada). Este ESTADO es inmutable y representa la realidad actual.",
            highlightElement = "state",
            icon = "📸"
        ),
        TutorialStep(
            stepNumber = 4,
            title = "UI: El Reflejo",
            description = "La interfaz reacciona automáticamente al cambio de estado. El círculo cambia de color y el aspersor se activa. Esta es la UI REACTIVA.",
            highlightElement = "ui",
            icon = "🖼️"
        ),
        TutorialStep(
            stepNumber = 5,
            title = "¡Experimenta!",
            description = "Ahora prueba tú mismo: presiona los botones y observa cómo fluye: Evento → Lógica → Estado → UI. Este es el Paradigma Híbrido Reactivo en acción.",
            highlightElement = "experiment",
            icon = "🚀"
        )
    )
}