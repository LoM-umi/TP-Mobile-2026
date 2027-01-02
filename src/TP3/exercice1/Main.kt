package exercice1

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

suspend fun telecharger(nom: String, duree: Long) {
    println("Debut : $nom")
    delay(duree)
    println("Fin : $nom")
}

suspend fun telechargerFichiers() = coroutineScope {
    launch { telecharger("Photo", 1000L) }
    launch { telecharger("Document", 2000L) }
    launch { telecharger("Video", 3000L) }
}

suspend fun telechargerFichiersSequentiel() {
    telecharger("Photo", 1000L)
    telecharger("Document", 2000L)
    telecharger("Video", 3000L)
}

fun main() = runBlocking {
    println("=== Version concurrente ===")
    println("Debut des telechargements")
    val debutConcurrent = System.currentTimeMillis()
    telechargerFichiers()
    val dureeConcurrent = System.currentTimeMillis() - debutConcurrent
    println("Tous les fichiers sont telecharges")
    println("Duree totale : $dureeConcurrent ms\n")

    println("=== Version sequentielle ===")
    println("Debut des telechargements")
    val debutSeq = System.currentTimeMillis()
    telechargerFichiersSequentiel()
    val dureeSeq = System.currentTimeMillis() - debutSeq
    println("Tous les fichiers sont telecharges")
    println("Duree totale : $dureeSeq ms")
}