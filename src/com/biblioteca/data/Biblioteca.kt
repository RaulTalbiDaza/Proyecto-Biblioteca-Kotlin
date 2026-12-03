package com.biblioteca.data

import com.biblioteca.models.Libro
import com.biblioteca.models.Prestamo
import com.biblioteca.models.Usuario

class Biblioteca{

    val libros = mutableListOf<Libro>()

    val usuarios = mutableListOf<Usuario>()

    val prestamos = mutableListOf<Prestamo>()
}