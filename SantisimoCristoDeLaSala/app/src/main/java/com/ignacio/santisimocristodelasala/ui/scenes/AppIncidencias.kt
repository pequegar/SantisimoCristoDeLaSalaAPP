package com.ignacio.santisimocristodelasala.ui.scenes

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ignacio.santisimocristodelasala.model.Incidencia
import com.ignacio.santisimocristodelasala.model.incidenciasEjemplo

@Preview(showBackground = true)
@Composable
fun AppIncidencias() {
    val nav = rememberNavController()
    var tecnico by rememberSaveable { mutableStateOf("") }
    val incidencias = remember { mutableListOf<Incidencia>().apply { addAll(incidenciasEjemplo) } }

    fun cerrar (id: Int){
        val i = incidencias.indexOfFirst { it.id == id }
        if(i>=0) incidencias[i] = incidencias[i].copy(cerrada = true)

    }

    NavHost(nav, startDestination = "Bienvenida") {
        composable("Bienvenida") {
            Scaffold { padding ->
                Bienvenida(
                    onEntrar = { nombre ->
                        tecnico = nombre
                        nav.navigate("Lista") {
                            popUpTo("Bienvenida") {
                                inclusive = true
                            }
                        }
                    },
                    modifier = Modifier.padding(padding)
                )
            }
        }
        composable("Lista") {
            pantallaLista(
                tecnico = tecnico,
                incidencias = incidencias,
                onAbrir = { id ->
                    nav.navigate("detalle/$id")
                }
            )

        }
        composable("detalle/{id}") { entrada ->
            val id = entrada.arguments?.getString("id")?.toIntOrNull()
            val incidencia = incidencias.find { it.id == id }
            if (incidencia != null) {
                PantallaDetalle(incidencia, onVolver = { nav.popBackStack() }, onCerrar = {cerrar(incidencia.id)})
            }
        }
    }
}