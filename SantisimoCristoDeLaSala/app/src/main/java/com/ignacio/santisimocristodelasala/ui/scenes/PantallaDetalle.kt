package com.ignacio.santisimocristodelasala.ui.scenes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ignacio.santisimocristodelasala.model.Incidencia
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(incidencia: Incidencia, onVolver: () -> Unit, onCerrar: () -> Unit) {
    var confirmar by remember { mutableStateOf(false) }
    val snackBar = remember { SnackbarHostState() }
    //acciones que se ejecutan mientras se ejecutan otras
    val scope = rememberCoroutineScope()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Incidencia - ${incidencia.titulo}") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Miau (soy un chino con hambre)"
                        )
                    }
                })
        },
        snackbarHost = { SnackbarHost(snackBar) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Text(incidencia.titulo, style = MaterialTheme.typography.headlineMedium)
            Text(incidencia.aula)
            Text(incidencia.prioridad.etiqueta)
            Text(if (incidencia.cerrada) "Cerrada" else "Abierta")
            Text(incidencia.descripcion, style = MaterialTheme.typography.headlineSmall)
        }
        if (!incidencia.cerrada) {
            Button(onClick = { confirmar = true }, modifier = Modifier.fillMaxWidth()) {
                Text("Cerrar incidencia")
            }
        }
    }
    if (confirmar) {
        AlertDialog(
            onDismissRequest = {
                confirmar = false
            },
            title = {
                Text("¿Quieres cerrar la incidencia?")
            },
            text = {
                Text("Pulsa cancelar para resolverla.")
            },
            confirmButton = {
                TextButton(onClick ={
                    confirmar = false
                    onCerrar()
                    scope.launch {
                        snackBar.showSnackbar("Incidencia cerrada")
                    }
                }) {
                    Text("Cerrar")
                }
            },
            dismissButton = {
                TextButton(onClick = {confirmar=true}) {
                    Text("Cancelar")
                }
            }

        )
    }
}