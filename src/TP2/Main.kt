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
    if (equipe.any { it.id == p.id }) {
        return "Doublon"
    }
    if (equipe.size >= 3) {
        return "Equipe complete"
    }
    equipe.add(p.recruter())
    return "Ajoute"
}

fun totalPV(equipe: List<Pokemon>): Int {
    return equipe.sumOf { it.stats.pv }
}

fun filtrer(source: Array<Pokemon>, type: Type): List<Pokemon> {
    return source.filter { it.type() == type }
}

fun retirer(equipe: MutableList<Pokemon>, id: Int): Boolean {
    return equipe.removeIf { it.id == id }
}

fun bilan(equipe: List<Pokemon>): IntArray {
    val total_atq = equipe.sumOf { it.stats.attaque }
    val total_def = equipe.sumOf { it.stats.defense }
    val types_distincts = equipe.map { it.type() }.toSet().size
    return intArrayOf(total_atq, total_def, types_distincts)
}

fun renforcer(equipe: List<Pokemon>, id: Int): Boolean {
    val p = equipe.firstOrNull {it.id == id} ?: return false
    p.stats.pv +=10
    return true
}

fun faireEvoluer(equipe: MutableList<Pokemon>, id: Int, source: Array<Pokemon>): String {
    val index = equipe.indexOfFirst { it.id == id }
    if (index == -1){
        return "Absent"
    }
    val evolution = equipe[index].evoluer(source) ?: return "Evolution indiponible"
    if (equipe.any {it.id == evolution.id}){
        return "Doublon"
    }
    equipe[index] = evolution
    return "Evolution : ${evolution.nom}"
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
                    println("Saisie invalide"); continue
                }
                val p = chercher(source, id)
                if (p == null) println("Introuvable")
                else if (choix == "2") afficher(p)
                else println(ajouter(equipe, p))
            }

            "4" -> {
                equipe.forEach { afficher(it) }
                println("Total : ${totalPV(equipe)} PV")
            }

            "5" -> {
                print("Type : ")
                val saisie = readLine()?.trim().orEmpty()
                val type = Type.values().firstOrNull { it.name.equals(saisie, true) }
                if (type == null) {
                    println("Type inconnu"); continue
                }
                val resultat = filtrer(source, type)
                if (resultat.isEmpty()) println("Aucun resultat")
                else resultat.forEach { afficher(it) }
            }

            "6", "8" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) {
                    println("Saisie invalide"); continue
                }
                if (choix == "6") println(if (retirer(equipe, id)) "Retire" else "Absent")
                else println(if (renforcer(equipe, id)) "+10 PV" else "Absent")
            }

            "7" -> {
                val bil = bilan(equipe)
                println("Attaque Totale : ${bil[0]} <==> Defense Totale : ${bil[1]} <==> Types Distincts : ${bil[2]}  ")
            }

            "9" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) {
                    println("Saisie invalide"); continue
                }
                println(faireEvoluer(equipe, id, source))
            }

            else -> println("Choix invalide")
        }
    }
}
