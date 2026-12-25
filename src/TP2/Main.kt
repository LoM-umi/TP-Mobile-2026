package TP2

// 1. Rechercher un Pokemon par son ID
fun chercher(source: Array<Pokemon>, id: Int): Pokemon? {
    for (p in source) {
        if (p.id == id) {
            return p
        }
    }
    return null
}

// 2. Ajouter un Pokemon a l'equipe
fun ajouter(equipe: MutableList<Pokemon>, p: Pokemon): String {

    if (equipe.any { it.id == p.id }) {
        return "Doublon"
    }

    if (equipe.size >= 3) {
        return "Equipe complete"
    }

    equipe.add(p.recruter())
    return "Ajoute"
}

// 3. Calculer le total des PV
fun totalPV(equipe: List<Pokemon>): Int {
    var total = 0

    for (p in equipe) {
        total += p.stats.pv
    }

    return total
}

// 4. Filtrer les Pokemon par type
fun filtrer(source: Array<Pokemon>, type: Type): List<Pokemon> {
    return source.filter { it.type() == type }
}

// 5. Retirer un Pokemon de l'equipe
fun retirer(equipe: MutableList<Pokemon>, id: Int): Boolean {

    val index = equipe.indexOfFirst { it.id == id }

    if (index == -1) {
        return false
    }

    equipe.removeAt(index)
    return true
}

// 6. Analyser la composition de l'equipe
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

// 7. Renforcer un Pokemon
fun renforcer(equipe: List<Pokemon>, id: Int): Boolean {

    val pokemon = equipe.firstOrNull { it.id == id }
        ?: return false

    pokemon.stats.pv += 10

    return true
}

// 8. Faire evoluer un Pokemon
fun faireEvoluer(
    equipe: MutableList<Pokemon>,
    id: Int,
    source: Array<Pokemon>
): String {

    val index = equipe.indexOfFirst { it.id == id }

    if (index == -1) {
        return "Absent"
    }

    val pokemon = equipe[index]

    val evolution = pokemon.evoluer(source)
        ?: return "Evolution indisponible"

    if (equipe.any { it.id == evolution.id }) {
        return "Doublon"
    }

    equipe[index] = evolution

    return "Evolution : ${evolution.nom}"
}

// Afficher un Pokemon
fun afficher(p: Pokemon) {
    println(
        "#${p.id} ${p.nom} | ${p.type()} | " +
                "${p.stats.pv} PV | ATQ ${p.stats.attaque} | " +
                "DEF ${p.stats.defense}"
    )
}

// Programme principal
fun main() {

    val source = catalogue()
    val equipe = mutableListOf<Pokemon>()

    while (true) {

        println("\n1. Catalogue   2. Chercher   3. Ajouter   4. Equipe")
        println("5. Filtrer     6. Retirer    7. Bilan     8. Renforcer")
        println("9. Evoluer     0. Quitter")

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

                println("Total attaque : ${resultat[0]}")
                println("Total defense : ${resultat[1]}")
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
