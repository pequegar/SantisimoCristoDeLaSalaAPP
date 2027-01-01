package com.ignacio.santisimocristodelasala.model


data class Alumno(
    val id: Int,
    val nombre: String,
    val nota: Int = 0,
    val cerrada: Boolean = false
)

val alumnos = listOf(
    Alumno(0,"Claudia",1)
)
