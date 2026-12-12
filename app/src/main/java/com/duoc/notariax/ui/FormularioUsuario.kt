package com.duoc.notariax.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.notariax.model.TipoUsuario
import com.duoc.notariax.model.UsuarioDto
import com.duoc.notariax.ui.theme.mostaza
import com.duoc.notariax.viewmodel.UsuarioViewModel

// Paleta de tonalidades negro y plomo consistente con InicioSesion
private val NegroFondo = Color(0xFF121110)
private val PlomoTarjeta = Color(0xFF1D1B19)
private val PlomoInput = Color(0xFF272522)
private val PlomoBorde = Color(0xFF3E3A35)
private val GrisTextoSecundario = Color(0xFFA8A29E)

@Composable
fun FormularioUsuari(
    viewModel: UsuarioViewModel,
    onIrInicioSesion: () -> Unit
) {
    val nombreCompleto by viewModel.nombreCompleto.collectAsState()
    val rut by viewModel.rut.collectAsState()
    val email by viewModel.email.collectAsState()
    val contrasena by viewModel.contrasena.collectAsState()
    val contrasenaRepetida by viewModel.contrasenaRepetida.collectAsState()
    val registroExito by viewModel.registroExito.collectAsState()

    val errorNombre by viewModel.errorNombre.collectAsState()
    val errorRut by viewModel.errorRut.collectAsState()
    val errorEmail by viewModel.errorEmail.collectAsState()
    val errorContrasena by viewModel.errorContrasena.collectAsState()
    val errorContrasenaRepetida by viewModel.errorContrasenaRepetida.collectAsState()

    var estaVisibleContrasena by remember { mutableStateOf(false) }
    var estaVisibleContrasenaRepetida by remember { mutableStateOf(false) }

    LaunchedEffect(registroExito) {
        if (registroExito) {
            onIrInicioSesion()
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
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PlomoTarjeta),
            border = BorderStroke(1.dp, PlomoBorde),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Crear cuenta",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = mostaza
                )
                Text(
                    text = "Completa tus datos para registrarte",
                    color = GrisTextoSecundario,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
                )

                // Input de Nombre Completo
                OutlinedTextField(
                    value = nombreCompleto,
                    onValueChange = {
                        viewModel.nombreCompleto.value = it
                        if (viewModel.errorNombre.value.isNotEmpty()) {
                            viewModel.limpiarErrorNombre()
                        }
                    },
                    label = { Text("Nombre Completo") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "Icono Nombre",
                            tint = mostaza
                        )
                    },
                    isError = errorNombre.isNotEmpty(),
                    supportingText = {
                        if (errorNombre.isNotEmpty()) {
                            Text(text = errorNombre, color = Color(0xFFFF6B6B))
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = mostaza,
                        focusedIndicatorColor = mostaza,
                        unfocusedIndicatorColor = PlomoBorde,
                        focusedLabelColor = mostaza,
                        unfocusedLabelColor = GrisTextoSecundario,
                        focusedContainerColor = PlomoInput,
                        unfocusedContainerColor = PlomoInput
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Input de Rut
                OutlinedTextField(
                    value = rut,
                    onValueChange = {
                        viewModel.rut.value = it
                        if (viewModel.errorRut.value.isNotEmpty()) {
                            viewModel.limpiarErrorRut()
                        }
                    },
                    label = { Text("Rut") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Badge,
                            contentDescription = "Icono Rut",
                            tint = mostaza
                        )
                    },
                    isError = errorRut.isNotEmpty(),
                    placeholder = { Text(text = "12.345.678-9", color = GrisTextoSecundario) },
                    supportingText = {
                        if (errorRut.isNotEmpty()) {
                            Text(text = errorRut, color = Color(0xFFFF6B6B))
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = mostaza,
                        focusedIndicatorColor = mostaza,
                        unfocusedIndicatorColor = PlomoBorde,
                        focusedLabelColor = mostaza,
                        unfocusedLabelColor = GrisTextoSecundario,
                        focusedContainerColor = PlomoInput,
                        unfocusedContainerColor = PlomoInput
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Input de Email
                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        viewModel.email.value = it
                        if (viewModel.errorEmail.value.isNotEmpty()) {
                            viewModel.limpiarErrorEmail()
                        }
                    },
                    label = { Text("Email") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Email,
                            contentDescription = "Icono Email",
                            tint = mostaza
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = errorEmail.isNotEmpty(),
                    placeholder = { Text(text = "ejemplo@gmail.com", color = GrisTextoSecundario) },
                    supportingText = {
                        if (errorEmail.isNotEmpty()) {
                            Text(text = errorEmail, color = Color(0xFFFF6B6B))
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = mostaza,
                        focusedIndicatorColor = mostaza,
                        unfocusedIndicatorColor = PlomoBorde,
                        focusedLabelColor = mostaza,
                        unfocusedLabelColor = GrisTextoSecundario,
                        focusedContainerColor = PlomoInput,
                        unfocusedContainerColor = PlomoInput
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Input de Contraseña
                OutlinedTextField(
                    value = contrasena,
                    onValueChange = {
                        viewModel.contrasena.value = it
                        if (viewModel.errorContrasena.value.isNotEmpty()) {
                            viewModel.limpiarErrorContrasena()
                        }
                    },
                    label = { Text("Contraseña") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = "Icono Contraseña",
                            tint = mostaza
                        )
                    },
                    isError = errorContrasena.isNotEmpty(),
                    placeholder = { Text(text = "Ingresa tu contraseña", color = GrisTextoSecundario) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = if (estaVisibleContrasena) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val imagenIcono = if (estaVisibleContrasena) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        val descripcion = if (estaVisibleContrasena) "Ocultar contraseña" else "Mostrar contraseña"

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
                            Text(text = errorContrasena, color = Color(0xFFFF6B6B))
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = mostaza,
                        focusedIndicatorColor = mostaza,
                        unfocusedIndicatorColor = PlomoBorde,
                        focusedLabelColor = mostaza,
                        unfocusedLabelColor = GrisTextoSecundario,
                        focusedContainerColor = PlomoInput,
                        unfocusedContainerColor = PlomoInput
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Input Repetir Contraseña
                OutlinedTextField(
                    value = contrasenaRepetida,
                    onValueChange = {
                        viewModel.contrasenaRepetida.value = it
                        if (viewModel.errorContrasenaRepetida.value.isNotEmpty()) {
                            viewModel.limpiarErrorContrasenaRepetida()
                        }
                    },
                    label = { Text("Repetir contraseña") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = "Icono Repetir Contraseña",
                            tint = mostaza
                        )
                    },
                    isError = errorContrasenaRepetida.isNotEmpty(),
                    placeholder = { Text(text = "Repite la contraseña", color = GrisTextoSecundario) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = if (estaVisibleContrasenaRepetida) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val imagenIcono = if (estaVisibleContrasenaRepetida) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        val descripcion = if (estaVisibleContrasenaRepetida) "Ocultar contraseña" else "Mostrar contraseña"

                        IconButton(onClick = { estaVisibleContrasenaRepetida = !estaVisibleContrasenaRepetida }) {
                            Icon(
                                imageVector = imagenIcono,
                                contentDescription = descripcion,
                                tint = GrisTextoSecundario
                            )
                        }
                    },
                    supportingText = {
                        if (errorContrasenaRepetida.isNotEmpty()) {
                            Text(text = errorContrasenaRepetida, color = Color(0xFFFF6B6B))
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = mostaza,
                        focusedIndicatorColor = mostaza,
                        unfocusedIndicatorColor = PlomoBorde,
                        focusedLabelColor = mostaza,
                        unfocusedLabelColor = GrisTextoSecundario,
                        focusedContainerColor = PlomoInput,
                        unfocusedContainerColor = PlomoInput
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Botón principal de registro
                Button(
                    onClick = {
                        viewModel.crearUsuario(
                            UsuarioDto(
                                nombre = nombreCompleto,
                                rut = rut,
                                email = email,
                                contrasena = contrasena,
                                tipo_usuario = TipoUsuario.cliente
                            )
                        )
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
                        text = "Registrarse",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 16.dp),
                    thickness = 1.dp,
                    color = PlomoBorde
                )

                // Botón secundario para volver al login
                OutlinedButton(
                    onClick = { onIrInicioSesion() },
                    border = BorderStroke(1.5.dp, mostaza),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = PlomoInput,
                        contentColor = mostaza
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = "Ya tengo cuenta",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}