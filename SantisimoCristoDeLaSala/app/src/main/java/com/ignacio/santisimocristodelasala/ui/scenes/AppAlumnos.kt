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
import com.ignacio.santisimocristodelasala.model.Alumno
import com.ignacio.santisimocristodelasala.model.alumnos

@Preview(showBackground = true)
@Composable
fun AppAlumnos() {
    val nav = rememberNavController()
    var contraseña by rememberSaveable { mutableStateOf("") }
    var idAlumno by rememberSaveable { mutableStateOf("") }
    val alumnos = remember { mutableListOf<Alumno>().apply { addAll(alumnos) } }

    fun cerrar(id: Int) {
        val i = alumnos.indexOfFirst { it.id == id }
        if (i >= 0) alumnos[i] = alumnos[i].copy(cerrada = true)

    }

    NavHost(nav, startDestination = "Bienvenido") {
        composable("Bienvenido") {
            Scaffold { padding ->
                Bienvenido(
                    onEntrar = { contrasenia ->
                        contraseña = contrasenia
                        nav.navigate("Lista Profesora") {
                            popUpTo("Bienvenido") {
                                inclusive = true
                            }
                        }
                    },
                    modifier = Modifier.padding(padding)
                )
            }
        }
        composable("Lista Profesora") {
            PantallaListaProfe(
                profe = contraseña,
                alumnos = alumnos,
                onAbrir = { id ->
                    nav.navigate("detalle/$id")
                },
                //funcion para que al pulsar el boton para volver a la pagina principal
                //te devuelva la pagina principal mediante el navhost
                onVolverInicio = {
                    nav.navigate("Bienvenido") {
                        popUpTo("Lista Profesora") {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable ( "Perfil Alumno" ){

        }
        composable("detalle/{id}") { entrada ->
            val id = entrada.arguments?.getString("id")?.toIntOrNull()
            val alumno = alumnos.find { it.id == id }
            if (alumno != null) {
                PantallaDetalle(
                    alumno,
                    onVolver = { nav.popBackStack() },
                    onCerrar = { cerrar(alumno.id) })
            }
        }
    }
}