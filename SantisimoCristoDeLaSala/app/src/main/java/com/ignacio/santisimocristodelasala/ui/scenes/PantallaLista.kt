package com.ignacio.santisimocristodelasala.ui.scenes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ignacio.santisimocristodelasala.model.Incidencia
import com.ignacio.santisimocristodelasala.ui.components.IncidenciaCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaLista(tecnico: String, incidencias: List<Incidencia>, onAbrir: (Int) -> Unit) {

    var menuAbierto by remember { mutableStateOf(false) }
    var ocultarCerradas by rememberSaveable { mutableStateOf(false) }
    var acercaDe by remember { mutableStateOf(false) }
    val visibles = if (ocultarCerradas) incidencias.filter { it.cerrada } else incidencias


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Usuario - $tecnico")
                },
                actions = {
                    IconButton(onClick = { menuAbierto = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "boton de mierda")
                    }
                    DropdownMenu(
                        expanded = menuAbierto,
                        onDismissRequest = { menuAbierto = false }) {
                        DropdownMenuItem(
                            text = { Text(if (!ocultarCerradas) "Mostrar cerradas" else "Mostrar todas") },
                            onClick = { ocultarCerradas = !ocultarCerradas ; menuAbierto = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Acerca de") },
                            onClick = { acercaDe = true ; menuAbierto = false}
                        )
                    }
                })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "boton de mierda")
            }
        }) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(visibles, key = { it.id }) { incidencia ->
                IncidenciaCard(incidencia, onCLick = { onAbrir(incidencia.id) })
            }
        }
    }
    if (acercaDe) {
        AlertDialog(
            onDismissRequest = { acercaDe = false },
            title = { Text("Incidencias IES Julio Verne") },
            text = {Text("Version 1.0 Creado por Ignacio Rodriguez")},
            confirmButton = { TextButton(onClick = {acercaDe = false}){
                Text("Cerrar")
            } }
        )
    }
}