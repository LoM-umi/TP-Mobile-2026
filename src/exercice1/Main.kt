package exercice1

import kotlinx.coroutines.*

// 1. Simuler un téléchargement
suspend fun telecharger(nom: String, duree: Long) {
    println("Debut : $nom")
    delay(duree)
    println("Fin : $nom")
}

// 2. Téléchargements en parallèle (concurrent)
suspend fun telechargerFichiers() = coroutineScope {
    launch { telecharger("Photo", 1000L) }
    launch { telecharger("Document", 2000L) }
    launch { telecharger("Video", 3000L) }
}

// 3. Téléchargements séquentiels
suspend fun telechargerFichiersSequentiel() {
    telecharger("Photo", 1000L)
    telecharger("Document", 2000L)
    telecharger("Video", 3000L)
}

fun main() = runBlocking {
    // Version concurrente
    println("--- Version concurrente ---")
    println("Debut des telechargements")
    val debutConcurrent = System.currentTimeMillis()
    telechargerFichiers()
    val dureeConcurrente = System.currentTimeMillis() - debutConcurrent
    println("Tous les fichiers sont telecharges")
    println("Duree totale : $dureeConcurrente ms\n")

    // Version séquentielle
    println("--- Version sequentielle ---")
    println("Debut des telechargements")
    val debutSequentiel = System.currentTimeMillis()
    telechargerFichiersSequentiel()
    val dureeSequentielle = System.currentTimeMillis() - debutSequentiel
    println("Tous les fichiers sont telecharges")
    println("Duree totale : $dureeSequentielle ms")
}