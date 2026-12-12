package com.duoc.notariax.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.notariax.model.EstadoTramitesUsuarios
import com.duoc.notariax.ui.theme.mostaza
import com.duoc.notariax.viewmodel.ProgresoTramiteViewModel

// Paleta de tonalidades negro y plomo consistente con todas las vistas
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)

@Composable
fun ProgresoTramite(
    viewModel: ProgresoTramiteViewModel,
    onRegresar: () -> Unit
) {
    val tramiteUsuario by viewModel.tramiteUsuario.collectAsState()
    val historial = tramiteUsuario?.historial ?: emptyList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(NegroFondo, Color(0xFF181614))
                )
            )
            .padding(horizontal = 24.dp, vertical = 36.dp)
    ) {
        // Botón de retroceso en contenedor plomo con borde
        Surface(
            shape = CircleShape,
            color = PlomoTarjeta,
            border = BorderStroke(1.dp, PlomoBorde),
            modifier = Modifier.size(44.dp)
        ) {
            IconButton(onClick = { onRegresar() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Retroceder",
                    modifier = Modifier.size(22.dp),
                    tint = mostaza
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        if (tramiteUsuario != null) {
            val esAbierto = tramiteUsuario!!.estado == EstadoTramitesUsuarios.abierto
            val estadoTexto = if (esAbierto) "Abierto" else "Finalizado"
            val colorEstado = if (esAbierto) mostaza else Color(0xFF4ADE80)

            // Tarjeta de resumen del trámite
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                border = BorderStroke(1.dp, PlomoBorde),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Text(
                        text = "Detalle del seguimiento",
                        color = GrisTextoSecundario,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = tramiteUsuario!!._tramite?.nombre ?: "Trámite notarial",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 14.dp),
                        thickness = 1.dp,
                        color = PlomoBorde
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = null,
                                tint = GrisTextoSecundario,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = tramiteUsuario!!.obtenerFechaFormateada(),
                                fontSize = 13.sp,
                                color = GrisTextoSecundario
                            )
                        }

                        // Insignia de estado contrastada
                        Surface(
                            color = PlomoInput,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, colorEstado.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = estadoTexto,
                                color = colorEstado,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Encabezado del historial
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Historial del trámite",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    color = mostaza
                )
                Text(
                    text = "${historial.size} eventos",
                    color = GrisTextoSecundario,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (historial.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                    border = BorderStroke(1.dp, PlomoBorde)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp, horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = null,
                            tint = GrisTextoSecundario,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Aún no hay registros",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Los avances del notario aparecerán en esta línea de tiempo.",
                            color = GrisTextoSecundario,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            } else {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                    border = BorderStroke(1.dp, PlomoBorde)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp)
                    ) {
                        itemsIndexed(historial) { index, evento ->
                            val esUltimo = index == historial.lastIndex
                            LineaDeTiempo(
                                evento = evento,
                                esElUltimo = esUltimo
                            )
                        }
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = mostaza)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Cargando información...",
                        color = GrisTextoSecundario,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}