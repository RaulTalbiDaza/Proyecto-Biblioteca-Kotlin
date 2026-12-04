package com.biblioteca.ui

import com.biblioteca.models.Libro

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

fun depurarOpcionBusqueda(): Int {

    while (true) {

        print("Seleccione una opción: ")

        val opcion = readlnOrNull()?.toIntOrNull()

        if (opcion != null && opcion in 0..2) {
            return opcion
        }

        println("Error: Introduce una opción válida (0-2).")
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


fun depurarIsbn(isbnsExistentes: List<String>): String {
    while (true) {
        print("Introduce el ISBN (10 o 13 dígitos): ")
        val isbn = readlnOrNull()?.trim()

        if (isbn == null || !isbn.matches(Regex("[0-9]+"))) {
            println("Error: El ISBN solo puede contener números.")
            continue
        }

        if (isbn.length != 10 && isbn.length != 13) {
            println("Error: El ISBN debe tener exactamente 10 o 13 dígitos.")
            continue
        }

        var valido = true

        if (isbn.length == 10) {
            var suma = 0

            for (i in isbn.indices) {
                suma += isbn[i].digitToInt() * (10 - i)
            }

            valido = suma % 11 == 0

        } else {
            var suma = 0

            for (i in 0 until 12) {
                val digito = isbn[i].digitToInt()

                if (i % 2 == 0) {
                    suma += digito
                } else {
                    suma += digito * 3
                }
            }

            val digitoControl = (10 - suma % 10) % 10

            valido = digitoControl == isbn[12].digitToInt()
        }

        if (!valido) {
            println("Error: El ISBN no es válido.")
            continue
        }

        if (isbn in isbnsExistentes) {
            println("Error: Este ISBN ya está registrado.")
            continue
        }

        return isbn
    }
}


fun menuBusqueda(libros: List<Libro>){

    do{
        println("====== ELIGE OPCIÓN DE BÚSQUEDA ======\n")

        println("0. Salir")
        println("1. Por título")
        println("2. Por autor\n")

        val opcion = depurarOpcionBusqueda()

        when (opcion) {
            0 -> {
                println("Saliendo...")
            }

            1 -> {
                println("Introduce el título del libro.")
                val titulo = readln().trim()

                if (titulo.isEmpty()) {
                    println("Error: El título no puede estar vacío.")
                    continue
                }

                var encontrado = false

                for (l in libros) {

                    if (l.titulo.contains(titulo, ignoreCase = true)) {

                        val estado = if(l.disponible) "Disponible" else "Prestado"

                        println("${l.isbn} - ${l.titulo} - ${l.autor} - $estado")

                        encontrado = true
                    }
                }

                if (!encontrado){
                    println("No se han encontrado libros con ese título.")
                }
            }

            2 -> {
                println("Introduce el autor del libro.")
                val autor = readln().trim()

                if (autor.isEmpty()) {
                    println("Error: El autor no puede estar vacío.")
                    continue
                }

                var encontrado = false

                for (l in libros) {

                    if (l.autor.contains(autor, ignoreCase = true)) {

                        val estado = if(l.disponible) "Disponible" else "Prestado"

                        println("${l.isbn} - ${l.titulo} - ${l.autor} - $estado")

                        encontrado = true
                    }
                }

                if (!encontrado){
                    println("No se han encontrado libros con ese autor.")
                }
            }
        }

    }while (opcion != 0)





}