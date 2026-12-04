package com.biblioteca.services

import com.biblioteca.models.Libro
import com.biblioteca.data.Biblioteca
import com.biblioteca.ui.depurarId
import com.biblioteca.ui.menuBusqueda

fun registrarLibro(libros: MutableList<Libro>) {

    val isbn = depurarId(libros.map { it.isbn })

    print("Introduce el título: ")
    val titulo = readln()

    print("Introduce el autor: ")
    val autor = readln()

    libros.add(Libro(isbn, titulo, autor))

    println("Libro registrado correctamente.")
}

fun listarLibros(libros: List<Libro>) {
    if (libros.isEmpty()){
        println("No hay libros registrados. Registra uno primero")
        return
    }

    println("ID  -  TITULO  -  AUTOR  -  DISPONIBLE")
    for (l in libros){

        println("${l.isbn} - ${l.titulo} - ${l.autor} - ${l.disponible}")
    }
}

fun buscarLibro(libros: List<Libro>) {
    if (libros.isEmpty()){
        println("No hay libros registrados. Registra uno primero")
        return
    }

    menuBusqueda(libros)
}