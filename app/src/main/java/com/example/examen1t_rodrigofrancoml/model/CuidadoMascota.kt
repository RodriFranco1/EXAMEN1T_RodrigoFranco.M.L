package com.example.examen1t_rodrigofrancoml.model

import java.io.Serializable

data class CuidadoMascota(
    // lo asigna el repositorio al guardarlo con serializable
    val id: Int = 0,
    val nombreMascota: String,
    val tipoCuidado: String,
    val notas: String,
    val fecha: String,
    val hora: String,
    val imagenRecurso: Int,
    val realizado: Boolean = false
) : Serializable