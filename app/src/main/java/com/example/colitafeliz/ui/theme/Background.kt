package com.example.colitafeliz.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

// Colores para el fondo
private val LightGreen = Color(0xFFF0FFF0) // Un verde muy claro, casi blanco
private val PatternGreen = Color(0xFFE0F2E0) // Un tono ligeramente más oscuro para las formas

@Composable
fun PatternedBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGreen) // Color de fondo base
            .drawBehind { // Dibujar las formas detrás del contenido
                // Forma 1 (superior)
                val path1 = Path().apply {
                    moveTo(0f, size.height * 0.1f)
                    quadraticBezierTo(
                        size.width * 0.2f, size.height * 0.25f,
                        size.width * 0.5f, size.height * 0.2f
                    )
                    quadraticBezierTo(
                        size.width * 0.8f, size.height * 0.15f,
                        size.width, size.height * 0.2f
                    )
                    lineTo(size.width, 0f)
                    lineTo(0f, 0f)
                    close()
                }
                drawPath(path = path1, color = PatternGreen)

                // Forma 2 (inferior)
                val path2 = Path().apply {
                    moveTo(0f, size.height * 0.9f)
                    quadraticBezierTo(
                        size.width * 0.3f, size.height * 0.8f,
                        size.width * 0.6f, size.height * 0.85f
                    )
                    quadraticBezierTo(
                        size.width * 0.9f, size.height * 0.9f,
                        size.width, size.height * 0.8f
                    )
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(path = path2, color = PatternGreen)
            }
    ) {
        content()
    }
}
