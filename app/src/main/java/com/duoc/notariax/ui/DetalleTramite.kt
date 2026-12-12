package com.duoc.notariax.ui

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.duoc.notariax.ui.theme.mostaza
import com.duoc.notariax.utils.crearUriImagenTemporal
import com.duoc.notariax.viewmodel.DetalleTramiteViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Paleta de tonalidades negro y plomo consistente con todas las vistas
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)

@Composable
fun DetalleTramite(
    onRegresar: () -> Unit,
    onTerminar: () -> Unit,
    viewmodel: DetalleTramiteViewModel
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val tramite by viewmodel.tramite.collectAsState()
    val listaArchivos by viewmodel.archivos.collectAsState()
    val esValido by viewmodel.esvalido.collectAsState()
    val erroArchivo by viewmodel.errorArchivo.collectAsState()
    var cargando by remember { mutableStateOf(false) }

    val selectorLauncherMultiple = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        viewmodel.agregarArchivos(uris)
    }

    var uriFotoTemporal by remember { mutableStateOf<Uri?>(null) }

    val camaraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { exito: Boolean ->
        if (exito && uriFotoTemporal != null) {
            viewmodel.agregarArchivos(listOf(uriFotoTemporal!!))
        }
    }

    val permisoCamaraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedido: Boolean ->
        if (concedido) {
            val nuevaUri = crearUriImagenTemporal(context)
            uriFotoTemporal = nuevaUri
            camaraLauncher.launch(nuevaUri)
        } else {
            Toast.makeText(
                context,
                "Se requiere permiso de cámara para tomar fotos",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    LaunchedEffect(esValido) {
        if (esValido) {
            onTerminar()
            viewmodel.cambiarEsValido()
        }
    }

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

        Spacer(Modifier.height(20.dp))

        if (tramite != null) {
            // Tarjeta con la información del trámite y requisitos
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
                        text = tramite!!.nombre,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = tramite!!.descripcion,
                        color = GrisTextoSecundario,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 14.dp),
                        thickness = 1.dp,
                        color = PlomoBorde
                    )

                    // Sub-sección contrastada para los documentos requeridos
                    Surface(
                        color = PlomoInput,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, PlomoBorde),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Documentos requeridos",
                                fontSize = 14.sp,
                                color = mostaza,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = tramite!!.documentos,
                                fontSize = 13.sp,
                                color = Color(0xFFE7E5E4),
                                lineHeight = 19.sp
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Botones de carga en tono plomo medio con borde mostaza
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { selectorLauncherMultiple.launch("*/*") },
                    border = BorderStroke(1.5.dp, mostaza),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = PlomoInput,
                        contentColor = mostaza
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.UploadFile,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Archivos",
                        maxLines = 1,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                }

                OutlinedButton(
                    onClick = {
                        val tienePermiso = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED

                        if (tienePermiso) {
                            val nuevaUri = crearUriImagenTemporal(context)
                            uriFotoTemporal = nuevaUri
                            camaraLauncher.launch(nuevaUri)
                        } else {
                            permisoCamaraLauncher.launch(Manifest.permission.CAMERA)
                        }
                    },
                    border = BorderStroke(1.5.dp, mostaza),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = PlomoInput,
                        contentColor = mostaza
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Cámara",
                        maxLines = 1,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Encabezado de archivos adjuntos
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Archivos adjuntos",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${listaArchivos.size} seleccionados",
                    color = GrisTextoSecundario,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Lista de archivos cargados
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(listaArchivos) { archivo ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
                        border = BorderStroke(1.dp, PlomoBorde)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = mostaza.copy(alpha = 0.16f),
                                modifier = Modifier.size(34.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Description,
                                        contentDescription = null,
                                        tint = mostaza,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                text = archivo.lastPathSegment ?: "Archivo seleccionado",
                                color = Color.White,
                                fontSize = 14.sp,
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            IconButton(onClick = { viewmodel.eliminarArchivo(archivo) }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Eliminar",
                                    tint = GrisTextoSecundario
                                )
                            }
                        }
                    }
                }
            }

            if (erroArchivo.isNotEmpty()) {
                Text(
                    text = erroArchivo,
                    color = Color(0xFFFF6B6B),
                    fontSize = 13.sp,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(vertical = 8.dp)
                )
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Botón principal de alto contraste
            Button(
                onClick = {
                    cargando = true
                    scope.launch {
                        delay(2000)
                        viewmodel.validar()
                        cargando = false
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
                if (cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.5.dp,
                        color = NegroFondo
                    )
                } else {
                    Text(
                        text = "Realizar trámite",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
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
                        text = "Cargando información del trámite...",
                        color = GrisTextoSecundario,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}