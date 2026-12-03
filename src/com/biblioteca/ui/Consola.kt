package com.biblioteca.ui

fun depurarOpcion(): Int {

    while (true) {

        print("Seleccione una opción: ")

        val opcion = readlnOrNull()?.toIntOrNull()

        if (opcion != null && opcion in 0..8) {
            return opcion
        }

        println("Error: Introduce una opción válida (0-8).")
    }
}