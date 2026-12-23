package TP2

fun chercher(source: Array<Pokemon>, id: Int): Pokemon? {
    for (p in source) {
        if (p.id == id) {
            return p
        }
    }
    return null
}

fun ajouter(equipe: MutableList<Pokemon>, p: Pokemon): String {
    // Vérifier les doublons
    if (equipe.any { it.id == p.id }) {
        return "Doublon"
    }
    // Vérifier si l'équipe est complète
    if (equipe.size >= 3) {
        return "Equipe complete"
    }
    // Ajouter une copie indépendante
    equipe.add(p.recruter())
    return "Ajoute"
}

fun totalPV(equipe: List<Pokemon>): Int {
    var total = 0
    for (p in equipe) {
        total += p.stats.pv
    }
    return total
}

fun filtrer(
    source: Array<Pokemon>,
    type: Type
): List<Pokemon> {

    return source.filter { it.type() == type }
}

fun retirer(equipe: MutableList<Pokemon>, id: Int): Boolean {
    val pokemon = equipe.find { it.id == id }
    if (pokemon == null) {
        return false
    }
    equipe.remove(pokemon)
    return true
}

fun bilan(equipe: List<Pokemon>): IntArray {
    var totalAttaque = 0
    var totalDefense = 0
    val types = mutableSetOf<Type>()
    for (p in equipe) {
        totalAttaque += p.stats.attaque
        totalDefense += p.stats.defense
        types.add(p.type())
    }
    return intArrayOf(
        totalAttaque,
        totalDefense,
        types.size
    )
}

fun renforcer(equipe: List<Pokemon>, id: Int): Boolean {
    for (p in equipe) {
        if (p.id == id) {
            p.stats.pv += 10
            return true
        }
    }
    return false
}

fun faireEvoluer(
    equipe: MutableList<Pokemon>,
    id: Int,
    source: Array<Pokemon>
): String {
    // 1. Rechercher le Pokémon dans l'équipe
    val index = equipe.indexOfFirst { it.id == id }
    if (index == -1) {
        return "Absent"
    }
    // 2. Vérifier si une évolution est disponible
    val nouveauPokemon = equipe[index].evoluer(source)
        ?: return "Evolution indisponible"
    // 3. Vérifier les doublons
    if (equipe.any { it.id == nouveauPokemon.id }) {
        return "Doublon"
    }
    // 4. Remplacer le Pokémon au même indice
    equipe[index] = nouveauPokemon
    return "Evolution : ${nouveauPokemon.nom}"
}

fun afficher(p: Pokemon) {
    println("#${p.id} ${p.nom} | ${p.type()} | ${p.stats.pv} PV | ATQ ${p.stats.attaque} | DEF ${p.stats.defense}")
}
fun main() {
    val source = catalogue()
    val equipe = mutableListOf<Pokemon>()
    while (true) {
        println("1. Catalogue   2. Chercher   3. Ajouter   4. Equipe")
        println("5. Filtrer     6. Retirer    7. Bilan     8. Renforcer   9. Evoluer   0. Quitter")
        print("Choix : ")
        when (val choix = readLine()?.trim() ?: return) {
            "0" -> return
            "1" -> source.forEach { afficher(it) }
            "2", "3" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) {
                    println("Saisie invalide")
                    continue
                }
                val p = chercher(source, id)
                if (p == null) {
                    println("Introuvable")
                } else if (choix == "2") {
                    afficher(p)
                } else {
                    println(ajouter(equipe, p))
                }
            }
            "4" -> {
                equipe.forEach { afficher(it) }
                println("Total : ${totalPV(equipe)} PV")
            }
            "5" -> {
                print("Type : ")
                val saisie = readLine()?.trim().orEmpty()
                val type = Type.values().firstOrNull {
                    it.name.equals(saisie, true)
                }
                if (type == null) {
                    println("Type inconnu")
                    continue
                }
                val resultat = filtrer(source, type)
                if (resultat.isEmpty()) {
                    println("Aucun resultat")
                } else {
                    resultat.forEach { afficher(it) }
                }
            }
            "6", "8" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) {
                    println("Saisie invalide")
                    continue
                }
                if (choix == "6") {
                    println(
                        if (retirer(equipe, id)) "Retire"
                        else "Absent"
                    )
                } else {
                    println(
                        if (renforcer(equipe, id)) "+10 PV"
                        else "Absent"
                    )
                }
            }
            "7" -> {
                val resultat = bilan(equipe)
                println("Attaque totale : ${resultat[0]}")
                println("Defense totale : ${resultat[1]}")
                println("Types distincts : ${resultat[2]}")
            }
            "9" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) {
                    println("Saisie invalide")
                    continue
                }
                println(faireEvoluer(equipe, id, source))
            }
            else -> println("Choix invalide")
        }
    }
}