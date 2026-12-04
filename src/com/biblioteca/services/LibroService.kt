package com.biblioteca.services

import com.biblioteca.models.Libro
import com.biblioteca.ui.depurarIsbn
import com.biblioteca.ui.menuBusqueda

fun registrarLibro(libros: MutableList<Libro>) {

    val isbn = depurarIsbn(libros.map { it.isbn })

    print("Introduce el título: ")
    val titulo = readln().trim()

    print("Introduce el autor: ")
    val autor = readln().trim()

    if (titulo.isEmpty() || autor.isEmpty()){
        println("ERROR: El título y el autor no pueden estar vacíos")
        return
    }

    libros.add(Libro(isbn, titulo, autor))

    println("Libro registrado correctamente.")
}

fun listarLibros(libros: List<Libro>) {
    if (libros.isEmpty()){
        println("No hay libros registrados. Registra uno primero")
        return
    }

    println("ISBN  -  TITULO  -  AUTOR  -  DISPONIBILIDAD")
    for (l in libros){

        val estado = if(l.disponible) "Disponible" else "Prestado"

        println("${l.isbn} - ${l.titulo} - ${l.autor} - $estado")
    }
}

fun buscarLibro(libros: List<Libro>) {
    if (libros.isEmpty()){
        println("No hay libros registrados. Registra uno primero")
        return
    }

    menuBusqueda(libros)
}