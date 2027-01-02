package TP3.exercice3

import kotlinx.coroutines.*

fun main() = runBlocking {
    val match = Match()

    val abonnement: Job = launch {
        match.score.collect {
            println("Score : ${it.domicile} - ${it.exterieur}")
        }
    }

    delay(500)
    match.butDomicile()
    delay(500)
    match.butExterieur()
    delay(500)
    match.butDomicile()
    delay(500)
    match.reinitialiser()
    delay(500)
    match.reinitialiser()
    delay(500)
    abonnement.cancelAndJoin()
}