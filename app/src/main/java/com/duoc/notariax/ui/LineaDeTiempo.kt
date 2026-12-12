package com.duoc.notariax.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.notariax.model.EventoHistorialDto
import com.duoc.notariax.ui.theme.mostaza

// Paleta de tonalidades negro y plomo consistente con todas las vistas
private val NegroFondo = Color(0xFF121110)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)

@Composable
fun LineaDeTiempo(
    evento: EventoHistorialDto,
    esElUltimo: Boolean
) {
    val color = when (evento.tipo) {
        "informativo" -> Color(0xFF38BDF8)
        "advertencia" -> mostaza
        "finalizado" -> Color(0xFF4ADE80)
        "rechazado" -> Color(0xFFFF6B6B)
        else -> mostaza
    }

    val icono = when (evento.tipo) {
        "informativo" -> Icons.Default.Info
        "advertencia" -> Icons.Default.Warning
        "finalizado" -> Icons.Default.CheckCircle
        "rechazado" -> Icons.Default.Error
        else -> Icons.Default.Info
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top
    ) {
        // Columna izquierda: nodo circular y línea conectora adaptable
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(34.dp)
                .fillMaxHeight()
        ) {
            Surface(
                shape = CircleShape,
                color = color.copy(alpha = 0.18f),
                border = BorderStroke(1.5.dp, color),
                modifier = Modifier.size(30.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icono,
                        contentDescription = null,
                        tint = color,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            if (!esElUltimo) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .padding(vertical = 4.dp)
                        .background(PlomoBorde)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Tarjeta del evento en tono plomo medio con borde sutil
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = if (esElUltimo) 0.dp else 14.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = PlomoInput),
            border = BorderStroke(1.dp, PlomoBorde)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Text(
                    text = evento.obtenerFechaFormateada(),
                    fontSize = 11.sp,
                    color = GrisTextoSecundario,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = evento.titulo,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = evento.descripcion,
                    fontSize = 13.sp,
                    color = Color(0xFFE7E5E4),
                    lineHeight = 18.sp
                )
            }
        }
    }
}