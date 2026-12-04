package com.biblioteca.ui

import com.biblioteca.data.Biblioteca
import com.biblioteca.services.buscarLibro
import com.biblioteca.services.devolverLibro
import com.biblioteca.services.listarLibros
import com.biblioteca.services.listarPrestamosActivos
import com.biblioteca.services.listarUsuarios
import com.biblioteca.services.registrarLibro
import com.biblioteca.services.registrarPrestamo
import com.biblioteca.services.registrarUsuario

fun menu(biblioteca: Biblioteca){

    do{
        println("====== BIBLIOTECA ======\n")

        println("0. Salir")
        println("1. Registrar libro")
        println("2. Registrar usuario")
        println("3. Listar libros")
        println("4. Listar usuarios")
        println("5. Realizar préstamo")
        println("6. Devolver libro")
        println("7. Consultar préstamos activos")
        println("8. Buscar libro\n")

        val opcion = depurarOpcion()

        when (opcion) {
            0 -> {
                println("Saliendo...")
            }

            1 -> {
                registrarLibro(biblioteca.libros)
            }

            2 -> {
                registrarUsuario(biblioteca.usuarios)
            }

            3 -> {
                listarLibros(biblioteca.libros)
            }

            4 -> {
                listarUsuarios(biblioteca.usuarios)
            }

            5 -> {
                registrarPrestamo(biblioteca.libros, biblioteca.usuarios, biblioteca.prestamos)
            }

            6 -> {
                devolverLibro(biblioteca.libros, biblioteca.prestamos)
            }

            7 -> {
                listarPrestamosActivos(biblioteca.prestamos, biblioteca.libros, biblioteca.usuarios)
            }

            8 -> {
                buscarLibro(biblioteca.libros)
            }

        }

    }while (opcion != 0)
}