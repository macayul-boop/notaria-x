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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.duoc.notariax.viewmodel.TomarTramiteViewlModel

// Paleta de tonalidades negro y plomo consistente con todas las vistas
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)

@Composable
fun TomarTramite(
    viewModel: TomarTramiteViewlModel,
    onRegresar: () -> Unit
) {
    val listaTramites by viewModel.listaTramites.collectAsState()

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

        Spacer(Modifier.height(28.dp))

        // Encabezado con contador
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column {
                Text(
                    text = "Bandeja notarial",
                    color = GrisTextoSecundario,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "Tomar trámites",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Surface(
                color = PlomoTarjeta,
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, PlomoBorde)
            ) {
                Text(
                    text = "${listaTramites.size} disponibles",
                    color = mostaza,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        if (listaTramites.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                border = BorderStroke(1.dp, PlomoBorde)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 36.dp, horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Inbox,
                        contentDescription = null,
                        tint = GrisTextoSecundario,
                        modifier = Modifier.size(34.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Sin trámites pendientes",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "No hay trámites esperando asignación en este momento.",
                        color = GrisTextoSecundario,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(listaTramites) { tramite ->
                    val esAbierto = tramite?.estado == EstadoTramitesUsuarios.abierto
                    val estadoTexto = when (tramite?.estado) {
                        EstadoTramitesUsuarios.abierto -> "Abierto"
                        EstadoTramitesUsuarios.finalizado -> "Finalizado"
                        null -> "Cargando"
                    }
                    val colorEstado = if (esAbierto) mostaza else Color(0xFF4ADE80)

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                        border = BorderStroke(1.dp, PlomoBorde),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = tramite?._tramite?.nombre ?: "Trámite notarial",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = tramite?.obtenerFechaFormateada() ?: "",
                                    fontSize = 12.sp,
                                    color = GrisTextoSecundario
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Insignia de estado sobre plomo medio
                            Surface(
                                color = PlomoInput,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, colorEstado.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = estadoTexto,
                                    color = colorEstado,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            if (tramite != null) {
                                Button(
                                    onClick = { viewModel.seleccionarTramite(tramite.id) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = mostaza,
                                        contentColor = NegroFondo
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(44.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AssignmentTurnedIn,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Seleccionar",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}