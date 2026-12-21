package TP2

fun chercher(source: Array<Pokemon>, id: Int): Pokemon? {
    for (p in source) {
        if (p.id == id) return p
    }
    return null
}

fun ajouter(equipe: MutableList<Pokemon>, p: Pokemon): String {
    for (x in equipe) {
        if (x.id == p.id) return "Deja dans l'equipe"
    }
    if (equipe.size >= 6) return "Equipe pleine"
    equipe.add(p)
    return p.nom + " ajoute"
}

fun totalPV(equipe: List<Pokemon>): Int {
    var total = 0
    for (p in equipe) {
        total = total + p.stats.pv
    }
    return total
}

fun filtrer(source: Array<Pokemon>, type: Type): List<Pokemon> {
    val resultat = mutableListOf<Pokemon>()
    for (p in source) {
        if (p.type() == type) resultat.add(p)
    }
    return resultat
}

fun retirer(equipe: MutableList<Pokemon>, id: Int): Boolean {
    for (i in 0 until equipe.size) {
        if (equipe[i].id == id) {
            equipe.removeAt(i)
            return true
        }
    }
    return false
}

fun bilan(equipe: List<Pokemon>): IntArray {
    var maxPV = 0
    for (p in equipe) {
        if (p.stats.pv > maxPV) maxPV = p.stats.pv
    }
    return intArrayOf(equipe.size, totalPV(equipe), maxPV)
}

fun renforcer(equipe: List<Pokemon>, id: Int): Boolean {
    for (p in equipe) {
        if (p.id == id) {
            p.stats.pv = p.stats.pv + 10
            return true
        }
    }
    return false
}

fun faireEvoluer(equipe: MutableList<Pokemon>, id: Int, source: Array<Pokemon>): String {
    var index = -1
    for (i in 0 until equipe.size) {
        if (equipe[i].id == id) index = i
    }
    if (index == -1) return "Absent"

    val suivantId = idSuivant(id)
    if (suivantId == null) return "Pas d'evolution possible"

    val suivant = chercher(source, suivantId)
    if (suivant == null) return "Introuvable"

    for (x in equipe) {
        if (x.id == suivantId) return "Deja dans l'equipe"
    }

    val ancien = equipe[index]
    equipe[index] = suivant
    return ancien.nom + " evolue en " + suivant.nom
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
                if (id == null) { println("Saisie invalide"); continue }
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
                if (type == null) { println("Type inconnu"); continue }
                val resultat = filtrer(source, type)
                if (resultat.isEmpty()) println("Aucun resultat")
                else resultat.forEach { afficher(it) }
            }
            "6", "8" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) { println("Saisie invalide"); continue }
                if (choix == "6") println(if (retirer(equipe, id)) "Retire" else "Absent")
                else println(if (renforcer(equipe, id)) "+10 PV" else "Absent")
            }
            "7" -> {
                val b = bilan(equipe)
                println("Pokemon : " + b[0] + " | Total PV : " + b[1] + " | PV max : " + b[2])
            }
            "9" -> {
                print("ID : ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) { println("Saisie invalide"); continue }
                println(faireEvoluer(equipe, id, source))
            }
            else -> println("Choix invalide")
        }
    }
}