package com.biblioteca.services

import com.biblioteca.models.Libro
import com.biblioteca.models.Usuario
import com.biblioteca.models.Prestamo
import java.time.LocalDate

fun registrarPrestamo(
    libros: MutableList<Libro>,
    usuarios: List<Usuario>,
    prestamos: MutableList<Prestamo>
) {

    if (libros.isEmpty()) {
        println("No hay libros registrados.")
        return
    }

    if (usuarios.isEmpty()) {
        println("No hay usuarios registrados.")
        return
    }

    print("Introduce el ISBN del libro: ")
    val isbn = readln().toIntOrNull()

    if (isbn == null) {
        println("Error: Introduce un ISBN válido.")
        return
    }

    val libro = libros.find { it.isbn == isbn }

    if (libro == null) {
        println("No existe ningún libro con ese ISBN.")
        return
    }

    if (!libro.disponible) {
        println("El libro no está disponible.")
        return
    }

    print("Introduce el ID del usuario: ")
    val idUsuario = readln().toIntOrNull()

    if (idUsuario == null) {
        println("Error: Introduce un ID válido.")
        return
    }

    val usuario = usuarios.find { it.idUsuario == idUsuario }

    if (usuario == null) {
        println("No existe ningún usuario con ese ID.")
        return
    }

    val fecha = LocalDate.now().toString()

    prestamos.add(Prestamo(isbn, idUsuario, fecha))

    val indiceLibro = libros.indexOf(libro)
    libros[indiceLibro] = libro.copy(disponible = false)

    println("Préstamo registrado correctamente.")
}

fun devolverLibro(
    libros: MutableList<Libro>,
    prestamos: MutableList<Prestamo>
) {

    if (prestamos.none { !it.devuelto }) {
        println("No hay préstamos activos.")
        return
    }

    print("Introduce el ISBN del libro que deseas devolver: ")
    val isbn = readln().toIntOrNull()

    if (isbn == null) {
        println("Error: Introduce un ISBN válido.")
        return
    }

    val prestamo = prestamos.find {
        it.isbn == isbn && !it.devuelto
    }

    if (prestamo == null) {
        println("No existe ningún préstamo activo para ese libro.")
        return
    }

    val indicePrestamo = prestamos.indexOf(prestamo)
    prestamos[indicePrestamo] = prestamo.copy(devuelto = true)

    val libro = libros.find { it.isbn == isbn }

    if (libro != null) {
        val indiceLibro = libros.indexOf(libro)
        libros[indiceLibro] = libro.copy(disponible = true)
    }

    println("Libro devuelto correctamente.")
}

fun listarPrestamosActivos(
    prestamos: List<Prestamo>,
    libros: List<Libro>,
    usuarios: List<Usuario>
) {

    val prestamosActivos = prestamos.filter { !it.devuelto }

    if (prestamosActivos.isEmpty()) {
        println("No hay préstamos activos.")
        return
    }

    println("ISBN - LIBRO - USUARIO - FECHA DE PRÉSTAMO")

    for (p in prestamosActivos) {

        val libro = libros.find { it.isbn == p.isbn }
        val usuario = usuarios.find { it.idUsuario == p.idUsuario }

        println(
            "${p.isbn} - ${libro?.titulo} - " +
                    "${usuario?.nombre} ${usuario?.apellido} - ${p.fechaPrestamo}"
        )
    }
}
