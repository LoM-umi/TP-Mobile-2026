package exercice2

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// 1. Créer le flux froid
fun temperatures(): Flow<Int> = flow {
    println("Demarrage du capteur")
    val listeTemps = listOf(18, 25, 32, 20, 35, 28)
    for (temp in listeTemps) {
        delay(300L)
        emit(temp)
    }
}

fun main() = runBlocking {
    // 2. Collecter les valeurs deux fois
    val flux = temperatures()
    println("Flux cree")
    delay(1000L)

    println("Premiere collecte")
    flux.collect { temp ->
        println("Temperature recue : $temp C")
    }

    println("Deuxieme collecte")
    flux.collect { temp ->
        println("Temperature recue : $temp C")
    }

    println("\n--- Operateurs intermediaires et terminaux ---")
    // 3. Opérateurs intermédiaires
    val alertes = flux
        .filter { it > 25 }
        .map { "Alerte : $it C" }
        .take(2)

    // 4. Opérateurs terminaux
    // a) collect
    alertes.collect { println(it) }

    // b) toList()
    val listeAlertes = alertes.toList()
    println(listeAlertes)

    // c) first()
    val premiereAlerte = alertes.first()
    println(premiereAlerte)
}