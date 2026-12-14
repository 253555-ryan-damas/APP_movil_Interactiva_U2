package com.example.horario.domain.model

import java.util.UUID

// Modelo para las ACTIVIDADES
data class Actividad(
    val id: String = UUID.randomUUID().toString(),
    val titulo: String,
    val hora: String,
    val duracion: String,
    val detalles: String,
    val estaHecha: Boolean = false
)
