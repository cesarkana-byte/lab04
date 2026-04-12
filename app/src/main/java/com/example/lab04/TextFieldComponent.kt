package com.example.lab04

import androidx.compose.material3.*
import androidx.compose.runtime.*

@Composable
fun TextFieldComponent() {
    var texto by remember { mutableStateOf("") }

    OutlinedTextField(
        value = texto,
        onValueChange = { texto = it },
        label = { Text("Ingrese texto") }
    )
}