package com.biblioteca.models

data class Libro(
    val isbn: Int,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
)