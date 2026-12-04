package com.biblioteca.models

data class Prestamo (
    val isbn: String,
    val idUsuario: Int,
    val fechaPrestamo: String,
    var devuelto: Boolean = false
)
