package exercice3

import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val match = Match()

    val job = launch {
        match.score.collect { s ->
            println("Score : ${s.domicile} - ${s.exterieur}")
        }
    }

    delay(500L)
    match.butDomicile()

    delay(500L)
    match.butExterieur()

    delay(500L)
    match.butDomicile()

    delay(500L)
    match.reinitialiser()

    delay(500L)
    match.reinitialiser()

    delay(500L)
    job.cancelAndJoin()
}