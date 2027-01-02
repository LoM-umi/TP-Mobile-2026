package exercice3

import kotlinx.coroutines.*

fun main() = runBlocking {
    val match = Match()

    // S'abonner aux changements
    val job = launch {
        match.score.collect { s ->
            println("Score: ${s.domicile} - ${s.exterieur}")
        }
    }

    // Simuler le match
    delay(500L)
    match.butDomicile()

    delay(500L)
    match.butExterieur()

    delay(500L)
    match.butDomicile()

    delay(500L)
    match.reinitialiser()

    delay(500L)
    match.reinitialiser() // Ma ghadi t-afficha walou hit l-etat ma tbeddelch

    delay(500L)
    job.cancelAndJoin()
}