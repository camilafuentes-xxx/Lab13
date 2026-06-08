package com.example.lab13

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun EjercicioFinal() {
    var vida by remember { mutableStateOf(3) }
    var moviendose by remember { mutableStateOf(false) }
    var mostrarExplosion by remember { mutableStateOf(false) }
    var juegoTerminado by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val colorNave by animateColorAsState(
        targetValue = when {
            vida == 3 -> Color(0xFF00BCD4)
            vida == 2 -> Color(0xFFFF9800)
            else -> Color(0xFFF44336)
        },
        animationSpec = tween(400),
        label = "colorNave"
    )

    val offsetX by animateDpAsState(
        targetValue = if (moviendose) 120.dp else (-120).dp,
        animationSpec = tween(durationMillis = 600),
        label = "movimientoNave"
    )

    val tamanoExplosion by animateDpAsState(
        targetValue = if (mostrarExplosion) 100.dp else 0.dp,
        animationSpec = tween(durationMillis = 300),
        label = "explosion"
    )

    LaunchedEffect(moviendose) {
        delay(650)
        if (!juegoTerminado) moviendose = !moviendose
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0D2B)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "🚀 SPACE DEFENDER",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "❤️ ".repeat(vida) + "🖤 ".repeat(3 - vida),
                fontSize = 28.sp
            )

            AnimatedContent(
                targetState = juegoTerminado,
                transitionSpec = {
                    fadeIn(tween(500)) togetherWith fadeOut(tween(500))
                },
                label = "estadoJuego"
            ) { terminado ->
                if (terminado) {
                    Text(
                        text = "💥 GAME OVER",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF44336)
                    )
                } else {
                    Box(contentAlignment = Alignment.Center) {
                        Box(
                            modifier = Modifier
                                .size(tamanoExplosion)
                                .clip(CircleShape)
                                .background(Color(0xFFFFEB3B).copy(alpha = 0.7f))
                        )
                        Box(
                            modifier = Modifier
                                .offset(x = offsetX)
                                .size(70.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(colorNave),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🚀", fontSize = 36.sp)
                        }
                    }
                }
            }

            if (!juegoTerminado) {
                Button(
                    onClick = {
                        if (vida > 1) {
                            vida--
                            mostrarExplosion = true
                            scope.launch {
                                delay(600)
                                mostrarExplosion = false
                            }
                        } else {
                            vida = 0
                            juegoTerminado = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336))
                ) {
                    Text("💥 Recibir Daño", color = Color.White)
                }
            }

            Button(
                onClick = {
                    vida = 3
                    juegoTerminado = false
                    mostrarExplosion = false
                    moviendose = false
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Text("🔄 Reiniciar", color = Color.White)
            }
        }
    }
}
