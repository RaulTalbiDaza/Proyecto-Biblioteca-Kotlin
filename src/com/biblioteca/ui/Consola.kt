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

fun depurarId(idsExistentes: List<Int>): Int {

    while (true) {

        print("Introduce el ID: ")

        val id = readlnOrNull()?.toIntOrNull()

        if (id == null || id <= 0) {
            println("Error: El ID debe ser un número entero positivo.")
            continue
        }

        if (id in idsExistentes) {
            println("Error: Este ID ya está registrado.")
            continue
        }

        return id
    }
}