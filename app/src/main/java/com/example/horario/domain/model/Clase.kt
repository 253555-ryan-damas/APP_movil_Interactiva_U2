package com.example.horario.domain.model

import java.util.UUID

// Modelo para el HORARIO ESCOLAR
data class Clase(
    val id: String = UUID.randomUUID().toString(),
    val nombreMateria: String,
    val dia: String,
    val hora: String,
    val profesor: String,
    val aula: String
)
