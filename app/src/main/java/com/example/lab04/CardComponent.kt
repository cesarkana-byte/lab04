
package com.example.lab04

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*

@Composable
fun CardComponent() {
    Card {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Título")
            Text("Contenido")
        }
    }
}