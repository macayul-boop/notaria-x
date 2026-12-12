package com.duoc.notariax.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.notariax.model.EstadoTramitesUsuarios
import com.duoc.notariax.ui.theme.mostaza
import com.duoc.notariax.viewmodel.ProgresoTramiteNotarioViewlModel

// Paleta de tonalidades negro y plomo consistente con todas las vistas
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)
private val RojoError = Color(0xFFFF6B6B)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgresoTramiteNotario(
    viewlModel: ProgresoTramiteNotarioViewlModel,
    onRegresar: () -> Unit
) {
    val tramiteUsuario by viewlModel.tramiteUsuario.collectAsState()
    val historial = tramiteUsuario?.historial ?: emptyList()

    var dropdownExpandido by remember { mutableStateOf(false) }
    val dropdownSeleccionado by viewlModel.opcionSeleccionada.collectAsState()
    val opcionesDropdown = viewlModel.opcionesDropdown

    val titulo by viewlModel.titulo.collectAsState()
    val descripcion by viewlModel.descripcion.collectAsState()

    val errorTitulo by viewlModel.errorTitulo.collectAsState()
    val errorDescripcion by viewlModel.errorDescripcion.collectAsState()

    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = mostaza,
        unfocusedBorderColor = PlomoBorde,
        errorBorderColor = RojoError,
        focusedLabelColor = mostaza,
        unfocusedLabelColor = GrisTextoSecundario,
        errorLabelColor = RojoError,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        errorTextColor = Color.White,
        cursorColor = mostaza,
        focusedContainerColor = PlomoInput,
        unfocusedContainerColor = PlomoInput,
        errorContainerColor = PlomoInput
    )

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
        // Barra superior: botón retroceder y finalizar trámite
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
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

            Button(
                onClick = { viewlModel.cambiarEstado() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = mostaza,
                    contentColor = NegroFondo
                ),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Finalizar trámite",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        if (tramiteUsuario != null) {
            val esAbierto = tramiteUsuario!!.estado == EstadoTramitesUsuarios.abierto
            val estadoTexto = if (esAbierto) "Abierto" else "Finalizado"
            val colorEstado = if (esAbierto) mostaza else Color(0xFF4ADE80)

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // 1. Tarjeta de resumen del trámite y cliente
                item {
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
                                text = "Gestión de expediente",
                                color = GrisTextoSecundario,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = tramiteUsuario!!._tramite?.nombre ?: "Trámite notarial",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = mostaza,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Cliente: ${tramiteUsuario!!._cliente?.nombre ?: "Sin asignar"}",
                                    fontSize = 14.sp,
                                    color = Color(0xFFE7E5E4),
                                    fontWeight = FontWeight.Medium
                                )
                            }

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
                }

                // 2. Tarjeta de formulario para crear nuevo evento
                item {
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
                            Text(
                                text = "Registrar avance",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = mostaza
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            OutlinedTextField(
                                value = titulo,
                                onValueChange = {
                                    viewlModel.modificarTitulo(it)
                                    if (errorTitulo.isNotEmpty()) {
                                        viewlModel.limpiarTituloError()
                                    }
                                },
                                label = { Text("Título") },
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                isError = errorTitulo.isNotEmpty(),
                                supportingText = {
                                    if (errorTitulo.isNotEmpty()) {
                                        Text(text = errorTitulo, color = RojoError, fontSize = 12.sp)
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = coloresCampo
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            OutlinedTextField(
                                value = descripcion,
                                onValueChange = {
                                    viewlModel.modificarDescripcion(it)
                                    if (errorDescripcion.isNotEmpty()) {
                                        viewlModel.limpiarDescripcionError()
                                    }
                                },
                                label = { Text("Descripción") },
                                shape = RoundedCornerShape(10.dp),
                                isError = errorDescripcion.isNotEmpty(),
                                supportingText = {
                                    if (errorDescripcion.isNotEmpty()) {
                                        Text(
                                            text = errorDescripcion,
                                            color = RojoError,
                                            fontSize = 12.sp
                                        )
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = coloresCampo
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            ExposedDropdownMenuBox(
                                expanded = dropdownExpandido,
                                onExpandedChange = { dropdownExpandido = !dropdownExpandido }
                            ) {
                                OutlinedTextField(
                                    value = dropdownSeleccionado,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Tipo / Estado del evento") },
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(
                                            expanded = dropdownExpandido
                                        )
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .menuAnchor()
                                        .fillMaxWidth(),
                                    colors = coloresCampo
                                )
                                ExposedDropdownMenu(
                                    expanded = dropdownExpandido,
                                    onDismissRequest = { dropdownExpandido = false },
                                    modifier = Modifier.background(PlomoInput)
                                ) {
                                    opcionesDropdown.forEach { opcion ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = opcion,
                                                    color = Color.White,
                                                    fontSize = 14.sp
                                                )
                                            },
                                            onClick = {
                                                viewlModel.seleccionarOpcion(opcion)
                                                dropdownExpandido = false
                                            }
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = { viewlModel.crearEvento() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = mostaza,
                                    contentColor = NegroFondo
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AddCircleOutline,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Crear evento",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }

                // 3. Sección de historial
                item {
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

                    Spacer(modifier = Modifier.height(12.dp))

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
                                    .padding(vertical = 28.dp, horizontal = 20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.History,
                                    contentDescription = null,
                                    tint = GrisTextoSecundario,
                                    modifier = Modifier.size(30.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Aún no hay registros",
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "Usa el formulario superior para agregar el primer avance.",
                                    color = GrisTextoSecundario,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    } else {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                            border = BorderStroke(1.dp, PlomoBorde)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp)
                            ) {
                                historial.forEachIndexed { index, evento ->
                                    val esUltimo = index == historial.lastIndex
                                    LineaDeTiempo(
                                        evento = evento,
                                        esElUltimo = esUltimo
                                    )
                                }
                            }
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