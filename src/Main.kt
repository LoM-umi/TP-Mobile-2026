
fun chercher(source: Array<Pokemon>, id: Int): Pokemon? {
    for (p in source) {
        if (p.id == id) return p
    }
    return null
}

fun filtrer(source: Array<Pokemon>, type: Type): List<Pokemon> {
    return source.filter { it.type() == type }
}

fun ajouter(equipe: MutableList<Pokemon>, p: Pokemon): String {
    if (equipe.any { it.id == p.id }) return "Doublon"
    if (equipe.size >= 3) return "Equipe complete"
    equipe.add(p.recruter())
    return "Ajoute"
}

fun totalPV(equipe: List<Pokemon>): Int {
    return equipe.sumOf { it.stats.pv }
}

fun retirer(equipe: MutableList<Pokemon>, id: Int): Boolean {
    return equipe.removeIf { it.id == id }
}

// 04. Analyser la composition de l'équipe
fun bilan(equipe: List<Pokemon>): IntArray {
    val totalAttaque = equipe.sumOf { it.stats.attaque }
    val totalDefense = equipe.sumOf { it.stats.defense }
    val typesDistincts = equipe.map { it.type() }.toSet().size
    return intArrayOf(totalAttaque, totalDefense, typesDistincts)
}

// 05. Renforcer un Pokémon de l'équipe
fun renforcer(equipe: List<Pokemon>, id: Int): Boolean {
    val p = equipe.find { it.id == id } ?: return false
    p.stats.pv += 10
    return true
}

// 06. Faire évoluer un Pokémon
fun faireEvoluer(equipe: MutableList<Pokemon>, id: Int, source: Array<Pokemon>): String {
    val index = equipe.indexOfFirst { it.id == id }
    if (index == -1) return "Absent"

    val evolution = equipe[index].evoluer(source) ?: return "Evolution indisponible"
    if (equipe.any { it.id == evolution.id }) return "Doublon"

    equipe[index] = evolution
    return "Evolution : ${evolution.nom}"
}

// Fonction utilitaire d'affichage
fun afficherPokemon(p: Pokemon) {
    println("#${p.id} ${p.nom} | ${p.type()} | ${p.stats.pv} PV | ATQ ${p.stats.attaque} | DEF ${p.stats.defense}")
}

fun main() {
    val source = catalogue // Vérifiez le nom exact de la variable dans Catalogue.kt
    val equipe = mutableListOf<Pokemon>()

    while (true) {
        println("\n=== MON POKÉDEX ===")
        println("1. Afficher le catalogue")
        println("2. Chercher un Pokémon par ID")
        println("3. Filtrer par type")
        println("4. Ajouter un Pokémon à l'équipe")
        println("5. Retirer un Pokémon de l'équipe")
        println("6. Afficher l'équipe et le total PV")
        println("7. Afficher le bilan de l'équipe")
        println("8. Renforcer un Pokémon (+10 PV)")
        println("9. Faire évoluer un Pokémon")
        println("0. Quitter")
        print("Votre choix : ")

        when (readlnOrNull()?.trim()) {
            "1" -> {
                source.forEach { afficherPokemon(it) }
            }
            "2" -> {
                print("ID à chercher : ")
                val id = readlnOrNull()?.toIntOrNull()
                val p = if (id != null) chercher(source, id) else null
                if (p != null) afficherPokemon(p) else println("Pokémon introuvable.")
            }
            "3" -> {
                print("Type (FEU, EAU, PLANTE, ELECTRIQUE, ROCHE, PSY) : ")
                val saisie = readlnOrNull()?.trim()?.uppercase()
                val type = Type.entries.find { it.name == saisie }
                if (type == null) {
                    println("Type inconnu.")
                } else {
                    val resultats = filtrer(source, type)
                    println("${resultats.size} résultat(s) :")
                    resultats.forEach { afficherPokemon(it) }
                }
            }
            "4" -> {
                print("ID du Pokémon à ajouter : ")
                val id = readlnOrNull()?.toIntOrNull()
                val p = if (id != null) chercher(source, id) else null
                if (p != null) {
                    println(ajouter(equipe, p))
                } else {
                    println("Pokémon introuvable dans le catalogue.")
                }
            }
            "5" -> {
                print("ID du Pokémon à retirer : ")
                val id = readlnOrNull()?.toIntOrNull()
                if (id != null && retirer(equipe, id)) {
                    println("Pokémon retiré.")
                } else {
                    println("Pokémon absent de l'équipe.")
                }
            }
            "6" -> {
                if (equipe.isEmpty()) {
                    println("L'équipe est vide.")
                } else {
                    equipe.forEach { afficherPokemon(it) }
                    println("Total: ${totalPV(equipe)} PV")
                }
            }
            "7" -> {
                val res = bilan(equipe)
                println("Attaque totale: ${res[0]} | Défense totale: ${res[1]} | Types distincts: ${res[2]}")
            }
            "8" -> {
                print("ID du Pokémon à renforcer : ")
                val id = readlnOrNull()?.toIntOrNull()
                if (id != null && renforcer(equipe, id)) {
                    println("Pokémon renforcé (+10 PV).")
                } else {
                    println("Pokémon absent de l'équipe.")
                }
            }
            "9" -> {
                print("ID du Pokémon à faire évoluer : ")
                val id = readlnOrNull()?.toIntOrNull()
                if (id != null) {
                    println(faireEvoluer(equipe, id, source))
                } else {
                    println("ID invalide.")
                }
            }
            "0" -> {
                println("Au revoir !")
                return
            }
            else -> println("Choix invalide.")
        }
    }
}