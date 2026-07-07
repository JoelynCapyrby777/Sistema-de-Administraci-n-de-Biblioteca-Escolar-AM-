package com.example.simplefiles

/**
 * Project: Simplefiles
 * From: com.example.simplefiles
 * Created by: yoelc
 * On: 07/07/2026
 * All rights reserved: 2026
 */
fun main() {

    val titulosLibros = mutableListOf<String>()
    val autoresLibros = mutableListOf<String>()
    val stocksLibros = mutableListOf<Int>()

    while (true) {
        mostrarMenu()

        val input = readln().toIntOrNull()
        if (input == null) {
            println("Por favor ingrese un numero valido.")
            continue
        }

        when (input) {
            1 -> {
                println("\n=== REGISTRAR LIBRO ===")

                val tituloLibro = validarTituloDupllicate(titulosLibros)
                val autorLibro = validarrString("Ingrese el autor del libro: ")
                val stockLibro = validarInt("Ingrese la cantidad total de libros que hay: ")

                titulosLibros.add(tituloLibro)
                autoresLibros.add(autorLibro)
                stocksLibros.add(stockLibro)

                println("¡Libro registrado con exito!")
            }

            2 -> {
                println("\n=== REGISTRAR PRESTAMO ===")

                val tituloPrestar = validarrString("Ingrese el nombre del libro a prestar: ")

                val index = titulosLibros.indexOf(tituloPrestar)

                if (index == -1) {
                    println("El libro '$tituloPrestar' no existe en el inventario.")
                } else {
                    println("Libro encontrado. Stock disponible: ${stocksLibros[index]}")

                    val cantidadSolicitada = validarInt("Ingrese la cantidad de ejemplares a prestar: ")

                    if (cantidadSolicitada > stocksLibros[index]) {
                        println("No hay suficientes ejemplares. Solo quedan ${stocksLibros[index]} disponibles.")
                    } else {

                        stocksLibros[index] = stocksLibros[index] - cantidadSolicitada

                        println("Prestamo exitoso. Has prestado $cantidadSolicitada ejemplares de '$tituloPrestar'.")
                        println("Nuevo stock disponible: ${stocksLibros[index]}")
                    }
                }
            }
            3 -> {
                println("\n=== CONSULTAR LIBRO ===")

                val tituloConsulta = validarrString("Ingrese el titulo del libro a consultar: ")

                val index = titulosLibros.indexOf(tituloConsulta)

                if (index == -1) {
                    println("El libro '$tituloConsulta' no se encuentra en el inventario.")
                } else {
                    val stockActual = stocksLibros[index]
                    val estado: String

                    if (stockActual == 0) {
                        estado = "Agotado"
                    } else if (stockActual == 1 || stockActual == 2) {
                        estado = "Pocas existencias"
                    } else {
                        estado = "Disponible"
                    }
                    println("""
                        --- Datos del Libro ---
                        Titulo: ${titulosLibros[index]}
                        Autor: ${autoresLibros[index]}
                        Ejemplares disponibles: $stockActual
                        Estado: $estado            
                        """.trimIndent())
                }
            }
            4 -> {
                println("\n=== CONSULTAR ESTADISTICAS ===")

                if (titulosLibros.isEmpty()) {
                    println("No hay libros registrados aun para mostrar estadisticas.")
                } else {
                    var totalEjemplares = 0
                    var maxEjemplares = -1
                    var minEjemplares = Int.MAX_VALUE
                    var indexMax = 0
                    var indexMin = 0
                    var librosAgotados = 0
                    var librosDisponibles = 0

                    for (i in stocksLibros.indices) {
                        val stockActual = stocksLibros[i]
                        totalEjemplares += stockActual

                        if (stockActual > maxEjemplares) {
                            maxEjemplares = stockActual
                            indexMax = i
                        } // Corregido: esta llave cerraba mal en tu codigo original

                        if (stockActual < minEjemplares) {
                            minEjemplares = stockActual
                            indexMin = i
                        }

                        if (stockActual == 0) {
                            librosAgotados++
                        } else {
                            librosDisponibles++
                        }
                    }

                    val totalLibros = titulosLibros.size
                    val promedio = totalEjemplares.toDouble() / totalLibros

                    println("""
                        Total de libros registrados: $totalLibros
                        Total de ejemplares en biblioteca: $totalEjemplares
                        Promedio de ejemplares por libro: $promedio
                        Libro con MAS ejemplares: '${titulosLibros[indexMax]}' ($maxEjemplares piezas)
                        Libro con MENOS ejemplares: '${titulosLibros[indexMin]}' ($minEjemplares piezas)
                        Cantidad de libros agotados (0 piezas): $librosAgotados
                        Cantidad de libros disponibles (1 o mas): $librosDisponibles
                        """.trimIndent())
                }
            }
            5 -> {
                println("Saliendo del programa...")
                return
            }
            else -> {
                println("Opcion invalida. Intente de nuevo.")
            }
        }
    }
}

fun mostrarMenu() {
    println("""
        
        === BIBLIOTECA ESCOLAR ===
        === Seleccione alguna de las siguientes opciones: 
        
        1. Registrar Libro
        2. Registrar Prestamo
        3. Consultar Libro
        4. Mostrar Estadisticas
        5. Salir 
       
        Ingrese su opcion: 
    """.trimIndent())
}

fun validarTituloDupllicate(titulosRegistrados: List<String>): String{
    while (true) {
        println("Ingrese el titulo del libro: ")
        val input = readln().trim()

        if (input.isEmpty()) {
            println("El titulo no puede estar vacio.\n")
            continue
        }

        if (titulosRegistrados.contains(input)) {
            println("Ese libro ya esta registrado. Ingresa otro titulo.\n")
            continue
        }
        return input
    }
}

fun validarrString(mensaje: String): String {
    while (true) {
        println(mensaje)
        val input = readln().trim()

        if (input.isEmpty()) {
            println("Este campo no puede estar vacio. Intenta de nuevo.\n")
            continue
        }

        return input
    }
}

fun validarInt(mensaje: String): Int {
    while (true) {
        println(mensaje)
        val input = readln().toIntOrNull()

        when {
            input == null -> {
                println("Debes ingresar un numero valido, no letras.\n")
            }
            input <= 0 -> {
                println("El stock no puede ser 0 o negativo.\n")
            }
            else -> {
                return input
            }
        }
    }
}