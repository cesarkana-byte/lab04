package com.example.lab04

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LazyColumnComponent() {
    val lista = listOf("Uno", "Dos", "Tres")
    Text("Cambio desde main y conflicto-rama")
    LazyColumn {
        items(lista) {
            Text(
                text = it,
                modifier = Modifier.padding(16.dp),
                fontSize = 20.sp
            )
        }
    }
}