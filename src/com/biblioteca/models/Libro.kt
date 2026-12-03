package com.biblioteca.models

data class Libro(
    val idLibro: Int,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
)