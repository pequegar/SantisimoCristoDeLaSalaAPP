package com.ignacio.santisimocristodelasala.model

enum class Prioridad(val etiqueta: String) {
    BAJA("Baja"),
    MEDIA("Media"),
    ALTA("Alta")
}

data class Incidencia(
    val id: Int,
    val titulo: String,
    val aula: String,
    val descripcion: String,
    val prioridad: Prioridad,
    val cerrada: Boolean = false
)

val incidenciasEjemplo = listOf(
    Incidencia(
        1,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 de torremnos",
        Prioridad.ALTA,
        false
    ),
    Incidencia(
        2,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 de tomolinos",
        Prioridad.MEDIA,
        true
    ),Incidencia(
        3,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 de toolinos",
        Prioridad.BAJA,
        true
    ),Incidencia(
        4,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 de tlinos",
        Prioridad.ALTA,
        false
    ),Incidencia(
        5,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 de torrems",
        Prioridad.ALTA,
        false
    ),Incidencia(
        6,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 de to",
        Prioridad.ALTA,
        false
    ),Incidencia(
        7,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 d",
        Prioridad.ALTA,
        false
    ),Incidencia(
        8,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 s",
        Prioridad.ALTA,
        false
    ),Incidencia(
        9,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado inos",
        Prioridad.ALTA,
        false
    ),Incidencia(
        10,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzolinos",
        Prioridad.ALTA,
        false
    ),Incidencia(
        11,
        "Maria dejame ver a los niños",
        "Juzgado 11 de torremolinos",
        "Juzgado 11 emolinos",
        Prioridad.ALTA,
        false
    ),
)