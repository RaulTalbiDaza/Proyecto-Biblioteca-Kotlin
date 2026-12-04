package com.biblioteca.services

import com.biblioteca.models.Usuario
import com.biblioteca.ui.depurarId

fun registrarUsuario(usuarios: MutableList<Usuario>) {

    val id = depurarId(usuarios.map { it.idUsuario })

    print("Introduce el nombre: ")
    val nombre = readln().trim()

    print("Introduce los apellidos: ")
    val apellidos = readln().trim()

    if (nombre.isEmpty() || apellidos.isEmpty()) {
        println("Error: El nombre y los apellidos no pueden estar vacíos.")
        return
    }

    usuarios.add(Usuario(id, nombre, apellidos))

    println("Usuario registrado correctamente.")
}

fun listarUsuarios(usuarios: List<Usuario>) {

    if (usuarios.isEmpty()) {
        println("No hay usuarios registrados. Registra uno primero.")
        return
    }

    println("ID - NOMBRE - APELLIDOS")

    for (u in usuarios) {
        println("${u.idUsuario} - ${u.nombre} - ${u.apellido}")
    }
}