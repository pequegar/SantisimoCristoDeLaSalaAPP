package com.ignacio.santisimocristodelasala.ui.scenes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ignacio.santisimocristodelasala.R
import com.ignacio.santisimocristodelasala.ui.theme.SantisimoCristoDeLaSalaTheme

@Composable
fun Bienvenida(onEntrar: (String) -> Unit, modifier: Modifier = Modifier) {
    var usuario by rememberSaveable() { mutableStateOf("") }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo de bienvenida",
            modifier = modifier.size(120.dp)
        )
        Text("Gestion de alumnado", style = MaterialTheme.typography.headlineMedium)
        Text("Departamento Conocimiento del Medio", style = MaterialTheme.typography.bodyLarge)
        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it },
            label = { Text("Usuario") },
            singleLine = true,
            modifier = Modifier.padding(top = 24.dp)
        )
        Button(
            onClick = { onEntrar(usuario.trim()) },
            enabled = usuario.isNotBlank(),
            modifier = modifier.padding(top = 24.dp)
        ) {
            Text("Entrar")
        }
    }
}