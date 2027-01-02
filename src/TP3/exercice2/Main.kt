package exercice2

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking

fun temperatures(): Flow<Int> = flow {
    println("Demarrage du capteur")
    val valeurs = listOf(18, 25, 32, 20, 35, 28)
    for (temp in valeurs) {
        delay(300L)
        emit(temp)
    }
}

fun main() = runBlocking {
    val flux = temperatures()
    println("Flux cree")
    delay(1000L)

    println("Premiere collecte")
    flux.collect { println("$it C") }

    println("Deuxieme collecte")
    flux.collect { println("$it C") }

    val alertes = flux
        .filter { it > 25 }
        .map { "Alerte : $it C" }
        .take(2)

    println("\n--- Operateurs terminaux ---")
    alertes.collect { println(it) }

    val listeAlertes = alertes.toList()
    println(listeAlertes)

    val premiereAlerte = alertes.first()
    println(premiereAlerte)
}