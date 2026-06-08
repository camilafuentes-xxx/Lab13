package com.example.lab13

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class EstadoPantalla { CARGANDO, CONTENIDO, ERROR }

@Composable
fun Ejercicio4() {
    var estado by remember { mutableStateOf(EstadoPantalla.CARGANDO) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedContent(
            targetState = estado,
            transitionSpec = {
                fadeIn(animationSpec = tween(600)) togetherWith
                fadeOut(animationSpec = tween(600))
            },
            label = "estadoAnimation"
        ) { estadoActual ->
            when (estadoActual) {
                EstadoPantalla.CARGANDO -> Text(
                    text = "⏳ Cargando...",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFF9800)
                )
                EstadoPantalla.CONTENIDO -> Text(
                    text = "✅ ¡Contenido listo!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4CAF50)
                )
                EstadoPantalla.ERROR -> Text(
                    text = "❌ Ocurrió un error",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFF44336)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { estado = EstadoPantalla.CARGANDO }) { Text("Cargando") }
            Button(onClick = { estado = EstadoPantalla.CONTENIDO }) { Text("Contenido") }
            Button(onClick = { estado = EstadoPantalla.ERROR }) { Text("Error") }
        }
    }
}
