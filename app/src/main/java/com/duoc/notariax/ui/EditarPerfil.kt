package com.duoc.notariax.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.duoc.notariax.ui.theme.mostaza
import com.duoc.notariax.viewmodel.EditarPerfilViewModel

// Paleta de tonalidades negro y plomo consistente con todas las vistas
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)
private val RojoError = Color(0xFFFF6B6B)

@Composable
fun EditarPerfil(
    onRegresar: () -> Unit,
    viewModel: EditarPerfilViewModel,
    navegacion: NavController
) {
    val nombreCompleto by viewModel.nombreCompleto.collectAsState()
    val rut by viewModel.rut.collectAsState()
    val email by viewModel.email.collectAsState()
    val contrasena by viewModel.contrasena.collectAsState()
    val contrasenaRepetida by viewModel.contrasenaRepetida.collectAsState()
    val edicionExito by viewModel.edicionExito.collectAsState()

    val errorNombre by viewModel.errorNombre.collectAsState()
    val errorRut by viewModel.errorRut.collectAsState()
    val errorEmail by viewModel.errorEmail.collectAsState()
    val errorContrasena by viewModel.errorContrasena.collectAsState()
    val errorContrasenaRepetida by viewModel.errorContrasenaRepetida.collectAsState()

    var estaVisibleContrasena by remember { mutableStateOf(false) }
    var estaVisibleContrasenaRepetida by remember { mutableStateOf(false) }
    var mostrarModal by remember { mutableStateOf(false) }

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
        errorContainerColor = PlomoInput,
        focusedPlaceholderColor = GrisTextoSecundario.copy(alpha = 0.6f),
        unfocusedPlaceholderColor = GrisTextoSecundario.copy(alpha = 0.6f)
    )

    LaunchedEffect(edicionExito) {
        if (edicionExito) {
            viewModel.resetEstadoEdicion()
            onRegresar()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.obtenerUsuario()
    }

    if (mostrarModal) {
        AlertDialog(
            onDismissRequest = { mostrarModal = false },
            title = {
                Text(
                    text = "Confirmar cambios",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            },
            text = {
                Text(
                    text = "¿Estás seguro de guardar los cambios realizados en tu perfil?",
                    color = GrisTextoSecundario,
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        mostrarModal = false
                        viewModel.guardarPerfil()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = mostaza,
                        contentColor = NegroFondo
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Confirmar",
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarModal = false }) {
                    Text(
                        text = "Cancelar",
                        color = GrisTextoSecundario
                    )
                }
            },
            containerColor = PlomoTarjeta,
            shape = RoundedCornerShape(16.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(NegroFondo, Color(0xFF181614))
                )
            )
            .verticalScroll(rememberScrollState())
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

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Configuración",
            color = GrisTextoSecundario,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = "Editar perfil",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(top = 2.dp)
        )

        Spacer(modifier = Modifier.height(22.dp))

        // Tarjeta contenedora del formulario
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
                    .padding(20.dp)
            ) {
                // Input de nombre
                OutlinedTextField(
                    value = nombreCompleto,
                    onValueChange = { viewModel.onNombreChanged(it) },
                    label = { Text("Nombre completo") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    isError = errorNombre.isNotEmpty(),
                    supportingText = {
                        if (errorNombre.isNotEmpty()) {
                            Text(text = errorNombre, color = RojoError, fontSize = 12.sp)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = coloresCampo
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Input de Rut
                OutlinedTextField(
                    value = rut,
                    onValueChange = { viewModel.onRutChanged(it) },
                    label = { Text("RUT") },
                    placeholder = { Text("12.345.678-9") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    isError = errorRut.isNotEmpty(),
                    supportingText = {
                        if (errorRut.isNotEmpty()) {
                            Text(text = errorRut, color = RojoError, fontSize = 12.sp)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = coloresCampo
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Input de email
                OutlinedTextField(
                    value = email,
                    onValueChange = { viewModel.onEmailChanged(it) },
                    label = { Text("Correo electrónico") },
                    placeholder = { Text("ejemplo@gmail.com") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    shape = RoundedCornerShape(10.dp),
                    isError = errorEmail.isNotEmpty(),
                    supportingText = {
                        if (errorEmail.isNotEmpty()) {
                            Text(text = errorEmail, color = RojoError, fontSize = 12.sp)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = coloresCampo
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Input de contraseña
                OutlinedTextField(
                    value = contrasena,
                    onValueChange = { viewModel.onContrasenaChanged(it) },
                    label = { Text("Nueva contraseña") },
                    placeholder = { Text("Ingresa tu nueva contraseña") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    isError = errorContrasena.isNotEmpty(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = if (estaVisibleContrasena) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val imagenIcono =
                            if (estaVisibleContrasena) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        val descripcion =
                            if (estaVisibleContrasena) "Ocultar contraseña" else "Mostrar contraseña"

                        IconButton(onClick = { estaVisibleContrasena = !estaVisibleContrasena }) {
                            Icon(
                                imageVector = imagenIcono,
                                contentDescription = descripcion,
                                tint = GrisTextoSecundario
                            )
                        }
                    },
                    supportingText = {
                        if (errorContrasena.isNotEmpty()) {
                            Text(text = errorContrasena, color = RojoError, fontSize = 12.sp)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = coloresCampo
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Input repetir contraseña
                OutlinedTextField(
                    value = contrasenaRepetida,
                    onValueChange = { viewModel.onContrasenaRepetidaChanged(it) },
                    label = { Text("Repetir nueva contraseña") },
                    placeholder = { Text("Repite la nueva contraseña") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    isError = errorContrasenaRepetida.isNotEmpty(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = if (estaVisibleContrasenaRepetida) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val imagenIcono =
                            if (estaVisibleContrasenaRepetida) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        val descripcion =
                            if (estaVisibleContrasenaRepetida) "Ocultar contraseña" else "Mostrar contraseña"

                        IconButton(onClick = {
                            estaVisibleContrasenaRepetida = !estaVisibleContrasenaRepetida
                        }) {
                            Icon(
                                imageVector = imagenIcono,
                                contentDescription = descripcion,
                                tint = GrisTextoSecundario
                            )
                        }
                    },
                    supportingText = {
                        if (errorContrasenaRepetida.isNotEmpty()) {
                            Text(text = errorContrasenaRepetida, color = RojoError, fontSize = 12.sp)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = coloresCampo
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (viewModel.validarFormulario()) {
                            mostrarModal = true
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
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Guardar cambios",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}