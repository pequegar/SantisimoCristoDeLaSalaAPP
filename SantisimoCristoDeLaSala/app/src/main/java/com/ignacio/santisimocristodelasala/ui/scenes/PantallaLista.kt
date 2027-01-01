package com.ignacio.santisimocristodelasala.ui.scenes

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.unit.dp
import com.ignacio.santisimocristodelasala.model.Alumno
import com.ignacio.santisimocristodelasala.ui.components.AlumnoCard
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextDecoration

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListaProfe(
    profe: String,
    alumnos: List<Alumno>,
    onAbrir: (Int) -> Unit,
    onVolverInicio: () -> Unit
) {

    var menuAbierto by remember { mutableStateOf(false) }
    var ocultarCerradas by rememberSaveable { mutableStateOf(false) }
    var acercaDe by remember { mutableStateOf(false) }
    val visibles = if (ocultarCerradas) alumnos.filter { it.cerrada } else alumnos
    var mostrarDialogo by remember { mutableStateOf(false) }
    //variable para controlar el contexto actual desde Compose
    val context = LocalContext.current


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onVolverInicio
                        ) {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowLeft,
                                contentDescription = "Volver al inicio"
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Claudia Lerda")
                    }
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
                            onClick = { ocultarCerradas = !ocultarCerradas; menuAbierto = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Acerca de") },
                            onClick = { acercaDe = true; menuAbierto = false }
                        )
                    }
                })
        },
        //boton de añadir alumnos
        floatingActionButton = {
            FloatingActionButton(onClick = {
                mostrarDialogo = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir alumno")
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
                AlumnoCard(incidencia, onCLick = { onAbrir(incidencia.id) })
            }
        }
    }
    if (acercaDe) {
        AlertDialog(
            onDismissRequest = { acercaDe = false },
            title = { Text("Proyecto TFG para Claudia Rodriguez Garcia") },
            //un poco de spam de mi github para que consulten mis proyectos
            //(mis proyectos son mas pobres que yo)
            text = {
                val url = "https://github.com/pequegar"

                Text(
                    buildAnnotatedString {
                        append("Version 1.0 Creado por Ignacio Rodriguez Garcia")
                        append("\n\nPara consultar mis proyectos entra ")

                        pushStringAnnotation(
                            tag = "URL",
                            annotation = url
                        )
                        withStyle(
                            SpanStyle(
                                color = Color.Blue,
                                textDecoration = TextDecoration.Underline
                            )
                        ) {
                            append("aquí")
                        }
                        pop()
                    },
                    modifier = Modifier.clickable {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        context.startActivity(intent)
                    }
                )
            },
            confirmButton = {
                TextButton(onClick = { acercaDe = false }) {
                    Text("Cerrar")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListaAlumno(alumno: String, alumnos: List<Alumno>, onAbrir: (Int) -> Unit) {

    var menuAbierto by remember { mutableStateOf(false) }
    var ocultarCerradas by rememberSaveable { mutableStateOf(false) }
    var acercaDe by remember { mutableStateOf(false) }
    val visibles = if (ocultarCerradas) alumnos.filter { it.cerrada } else alumnos
    var mostrarDialogo by remember { mutableStateOf(false) }
    //variable para controlar el contexto actual desde Compose
    val context = LocalContext.current


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Usuario - $alumno")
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
                            onClick = { ocultarCerradas = !ocultarCerradas; menuAbierto = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Acerca de") },
                            onClick = { acercaDe = true; menuAbierto = false }
                        )
                    }
                })
        },
        //boton de añadir alumnos
        floatingActionButton = {
            FloatingActionButton(onClick = {
                mostrarDialogo = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir alumno")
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
                AlumnoCard(incidencia, onCLick = { onAbrir(incidencia.id) })
            }
        }
    }
    if (acercaDe) {
        AlertDialog(
            onDismissRequest = { acercaDe = false },
            title = { Text("Proyecto TFG para Claudia Rodriguez Garcia") },
            //un poco de spam de mi github para que consulten mis proyectos
            //(mis proyectos son mas pobres que yo)
            text = {
                val url = "https://github.com/pequegar"

                Text(
                    buildAnnotatedString {
                        append("Version 1.0 Creado por Ignacio Rodriguez Garcia")
                        append("\n\nPara consultar mis proyectos entra ")

                        pushStringAnnotation(
                            tag = "URL",
                            annotation = url
                        )
                        withStyle(
                            SpanStyle(
                                color = Color.Blue,
                                textDecoration = TextDecoration.Underline
                            )
                        ) {
                            append("aquí")
                        }
                        pop()
                    },
                    modifier = Modifier.clickable {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        context.startActivity(intent)
                    }
                )
            },
            confirmButton = {
                TextButton(onClick = { acercaDe = false }) {
                    Text("Cerrar")
                }
            }
        )
    }
}