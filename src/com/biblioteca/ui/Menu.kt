package com.biblioteca.ui

import com.biblioteca.data.Biblioteca

fun menu(biblioteca: Biblioteca){

    do{
        println("====== BBIBLIOTECA ======")

        println("0. Salir")
        println("1. Registrar libro")
        println("2. Registrar usuario")
        println("3. Listar libros")
        println("4. Listar usuarios")
        println("5. Realizar préstamo")
        println("6. Devolver libro")
        println("7. Consultar préstamos activos")
        println("8. Buscar libro")

        val opcion = depurarOpcion()

        when (opcion) {

        }

    }while (opcion != 0)





}