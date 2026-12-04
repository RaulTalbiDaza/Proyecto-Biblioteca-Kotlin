package com.biblioteca.services

import com.biblioteca.models.Libro
import com.biblioteca.data.Biblioteca
import com.biblioteca.ui.depurarId

fun registrarLibro(libros: MutableList<Libro>) {

    val id = depurarId(libros.map { it.idLibro })

    print("Introduce el título: ")
    val titulo = readln()

    print("Introduce el autor: ")
    val autor = readln()

    libros.add(Libro(id, titulo, autor))

    println("Libro registrado correctamente.")
}

fun listarLibros(libros: List<Libro>) {
    if (libros.isEmpty()){
        println("No hay libros registrados. Registra uno primero")
        return
    }

    println("ID  -  TITULO  -  AUTOR  -  DISPONIBLE")
    for (l in libros){

        println("${l.idLibro} - ${l.titulo} - ${l.autor} - ${l.disponible}")
    }
}