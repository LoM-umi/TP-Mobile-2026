package TP3.exercice2

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun temperatures(): Flow<Int> = flow {
    println("Demarrage du capteur")
    for (t in listOf(18, 25, 32, 20, 35, 28)) {
        delay(300)
        emit(t)
    }
}

fun main() = runBlocking {
    val flux = temperatures()
    println("Flux cree")
    delay(1000)

    println("Premiere collecte")
    flux.collect { println(it) }

    println("Deuxieme collecte")
    flux.collect { println(it) }

    val alertes = flux
        .filter { it > 25 }
        .map { "Alerte : $it C" }
        .take(2)

    println("--- collect ---")
    alertes.collect { println(it) }

    println("--- toList ---")
    println(alertes.toList())

    println("--- first ---")
    println(alertes.first())
}