
package TP2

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

// 1. Chercher un Pokemon par son identifiant
fun chercher(source: Array<Pokemon>, id: Int): Pokemon? {
    for (pokemon in source) {
        if (pokemon.id == id) {
            return pokemon
        }
    }
    return null
}

// 2. Filtrer les Pokemon par type
fun filtrer(source: Array<Pokemon>, type: Type): List<Pokemon> {
    return source.filter { it.type() == type }
}

// 3. Calculer le total des PV de l'equipe
fun totalPV(equipe: List<Pokemon>): Int {
    return equipe.sumOf { it.stats.pv }
}

// 4. Retirer un Pokemon de l'equipe
fun retirer(equipe: MutableList<Pokemon>, id: Int): Boolean {
    val index = equipe.indexOfFirst { it.id == id }

    if (index == -1) {
        return false
    }

    equipe.removeAt(index)
    return true
}

// 5. Calculer le bilan de l'equipe
fun bilan(equipe: List<Pokemon>): IntArray {
    val totalAttaque = equipe.sumOf { it.stats.attaque }
    val totalDefense = equipe.sumOf { it.stats.defense }
    val nombreTypes = equipe.map { it.type() }.toSet().size

    return intArrayOf(totalAttaque, totalDefense, nombreTypes)
}

// 6. Renforcer un Pokemon (+10 PV)
fun renforcer(equipe: List<Pokemon>, id: Int): Boolean {
    val pokemon = equipe.find { it.id == id } ?: return false

    pokemon.stats.pv += 10
    return true
}

// 7. Faire evoluer un Pokemon
fun faireEvoluer(
    equipe: MutableList<Pokemon>,
    id: Int,
    source: Array<Pokemon>
): String {

    val index = equipe.indexOfFirst { it.id == id }

    if (index == -1) {
        return "Absent"
    }

    val pokemonActuel = equipe[index]
    val pokemonEvolution = pokemonActuel.evoluer(source)
        ?: return "Evolution indisponible"

    if (equipe.any { it.id == pokemonEvolution.id }) {
        return "Doublon"
    }

    equipe[index] = pokemonEvolution

    return "Evolution : ${pokemonEvolution.nom}"
}

// 8. Programme principal
fun main() {

    val source = catalogue()
    val equipe = mutableListOf<Pokemon>()

    println("===== MON POKEDEX KOTLIN =====")

    println("\n--- Recherche ---")
    println(chercher(source, 21)?.nom ?: "Pokemon introuvable")

    println("\n--- Filtrage ---")
    println("Pokemon de type FEU : ${filtrer(source, Type.FEU).size}")

    println("\n--- Ajout des Pokemon ---")
    val ids = listOf(11, 11, 21, 31, 41)

    for (id in ids) {
        val pokemon = chercher(source, id)
        if (pokemon != null) {
            println("Ajout de ${pokemon.nom} : ${ajouter(equipe, pokemon)}")
        }
    }

    println("\n--- Equipe ---")
    for (pokemon in equipe) {
        println("${pokemon.nom} | PV : ${pokemon.stats.pv}")
    }

    println("Total PV : ${totalPV(equipe)}")

    println("\n--- Bilan ---")
    val resultat = bilan(equipe)
    println("Attaque totale : ${resultat[0]}")
    println("Defense totale : ${resultat[1]}")
    println("Nombre de types : ${resultat[2]}")

    println("\n--- Renforcement ---")
    println("Renforcement : ${renforcer(equipe, 11)}")
    println("Renforcement : ${renforcer(equipe, 11)}")
    println("PV de Charmander : ${chercher(equipe.toTypedArray(), 11)?.stats?.pv}")

    println("\n--- Evolution ---")
    println(faireEvoluer(equipe, 11, source))

    println("\n--- Retrait ---")
    println("Retrait : ${retirer(equipe, 21)}")

    println("\n--- Equipe finale ---")
    for (pokemon in equipe) {
        println("${pokemon.nom} | PV : ${pokemon.stats.pv}")
    }

    println("Total PV final : ${totalPV(equipe)}")
}
