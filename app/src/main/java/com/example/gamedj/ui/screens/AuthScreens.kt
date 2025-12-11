package com.example.gamedj.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gamedj.ui.controller.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    vm: AuthViewModel,
    onGoToRegister: () -> Unit,
    onGoToForgot: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    val error = vm.lastError

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TopAppBar(title = { Text("Iniciar sesión", fontWeight = FontWeight.Bold) })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = pass, onValueChange = { pass = it }, label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth())
        if (!error.isNullOrBlank()) Text("⚠️ $error")
        Button(onClick = { vm.login(email, pass) }, modifier = Modifier.fillMaxWidth()) {
            Text("Entrar")
        }
        OutlinedButton(onClick = onGoToRegister, modifier = Modifier.fillMaxWidth()) {
            Text("Crear cuenta")
        }
        TextButton(onClick = onGoToForgot, modifier = Modifier.fillMaxWidth()) {
            Text("¿Olvidaste tu contraseña?")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    vm: AuthViewModel,
    onGoToLogin: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    val error = vm.lastError

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TopAppBar(title = { Text("Crear cuenta", fontWeight = FontWeight.Bold) })
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = pass, onValueChange = { pass = it }, label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth())
        if (!error.isNullOrBlank()) Text("⚠️ $error")
        Button(onClick = { vm.register(name, email, pass) }, modifier = Modifier.fillMaxWidth()) {
            Text("Registrarme")
        }
        OutlinedButton(onClick = onGoToLogin, modifier = Modifier.fillMaxWidth()) {
            Text("Ya tengo cuenta")
        }
    }
}


