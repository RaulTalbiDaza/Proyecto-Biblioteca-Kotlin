package com.biblioteca.models

data class Libro(
    val isbn: String,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
)