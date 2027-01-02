package TP3.exercice1

import kotlinx.coroutines.*

suspend fun telecharger(nom: String, duree: Long) {
    println("Debut : $nom")
    delay(duree)
    println("Fin : $nom")
}

suspend fun telechargerFichiers() {
    coroutineScope {
        launch { telecharger("Photo", 1000) }
        launch { telecharger("Document", 2000) }
        launch { telecharger("Video", 3000) }
    }
}

suspend fun telechargerFichiersSequentiel() {
    telecharger("Photo", 1000)
    telecharger("Document", 2000)
    telecharger("Video", 3000)
}

fun main() = runBlocking {
    println("--- Version concurrente ---")
    println("Debut des telechargements")
    var debut = System.currentTimeMillis()
    telechargerFichiers()
    var duree = System.currentTimeMillis() - debut
    println("Tous les fichiers sont telecharges")
    println("Duree totale : $duree ms")

    println("--- Version sequentielle ---")
    println("Debut des telechargements")
    debut = System.currentTimeMillis()
    telechargerFichiersSequentiel()
    duree = System.currentTimeMillis() - debut
    println("Tous les fichiers sont telecharges")
    println("Duree totale : $duree ms")
}