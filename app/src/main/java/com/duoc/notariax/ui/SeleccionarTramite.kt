package com.duoc.notariax.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import com.duoc.notariax.ui.theme.mostaza
import com.duoc.notariax.viewmodel.SeleccionarTramiteViewModel

// Paleta de tonalidades negro y plomo consistente con las vistas anteriores
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)

@Composable
fun SeleccionarTramite(
    onContinuar: (String) -> Unit,
    onRegresar: () -> Unit,
    viewModel: SeleccionarTramiteViewModel
) {
    val listaTramites by viewModel.listaTramites.collectAsState()
    val seleccionadoId by viewModel.tramiteSeleccionado.collectAsState()
    val esValido by viewModel.esValido.collectAsState()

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

        // Encabezado
        Text(
            text = "Tipos de trámites",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Selecciona el tipo de trámite que necesitas realizar",
            color = GrisTextoSecundario,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        // Lista de opciones en tarjetas plomo interactivas
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            listaTramites.forEach { tramite ->
                val estaSeleccionado = tramite.id == seleccionadoId

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.seleccionarTramite(tramite.id) },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (estaSeleccionado) PlomoInput else PlomoTarjeta
                    ),
                    border = BorderStroke(
                        width = if (estaSeleccionado) 1.5.dp else 1.dp,
                        color = if (estaSeleccionado) mostaza else PlomoBorde
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = if (estaSeleccionado) 6.dp else 2.dp
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (estaSeleccionado) mostaza.copy(alpha = 0.2f) else PlomoInput,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Description,
                                    contentDescription = null,
                                    tint = if (estaSeleccionado) mostaza else GrisTextoSecundario,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Text(
                            text = tramite.nombre,
                            color = if (estaSeleccionado) Color.White else Color(0xFFE7E5E4),
                            fontSize = 15.sp,
                            fontWeight = if (estaSeleccionado) FontWeight.SemiBold else FontWeight.Normal,
                            modifier = Modifier.weight(1f)
                        )

                        Checkbox(
                            checked = estaSeleccionado,
                            onCheckedChange = {
                                viewModel.seleccionarTramite(tramite.id)
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = mostaza,
                                uncheckedColor = GrisTextoSecundario,
                                checkmarkColor = NegroFondo
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        if (esValido.isNotEmpty()) {
            Text(
                text = esValido,
                color = Color(0xFFFF6B6B),
                fontSize = 13.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 12.dp)
            )
        }

        Button(
            onClick = {
                viewModel.validar()
                if (viewModel.tramiteSeleccionado.value != null) {
                    onContinuar(seleccionadoId.toString())
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = mostaza,
                contentColor = NegroFondo
            ),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Continuar",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}