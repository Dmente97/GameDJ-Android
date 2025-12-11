package com.example.gamedj.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gamedj.ui.controller.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(
    vm: AuthViewModel,
    onBackToLogin: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var newPass by remember { mutableStateOf("") }
    val error = vm.lastError

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TopAppBar(
            title = { Text("Recuperar contraseña", fontWeight = FontWeight.Bold) },
            navigationIcon = {
                IconButton(onClick = onBackToLogin) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        )

        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Email registrado") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = newPass, onValueChange = { newPass = it },
            label = { Text("Nueva contraseña") },
            modifier = Modifier.fillMaxWidth()
        )

        if (!error.isNullOrBlank()) Text("⚠️ $error")

        Button(
            onClick = { vm.resetPassword(email, newPass) { onBackToLogin() } },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar y volver al login")
        }
    }
}

