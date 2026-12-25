package TP1

fun soigner(pv: Int, quantite: Int = 25, max: Int = 100): Int {
    return Math.min(pv + quantite, max)
}

fun degatsNormaux(base: Int): Int = base

fun attaquer(pv: Int, base: Int, calcul: (Int) -> Int): Int {
    return if (pv - calcul(base) < 0) 0 else pv - calcul(base)
}

fun chance(pourcentage: Int): Boolean {
    return Math.random() * 100 < pourcentage
}

fun lireChoix(): Int {
    while (true) {
        val saisie = readln()
        try {
            val choix = saisie.toInt()
            if (choix == 1 || choix == 2) return choix
            else throw NumberFormatException()
        } catch (_: NumberFormatException) {
            println("Le choix doit etre un nombre 1 ou 2")
        }
    }
}

fun main() {
    val pvMax = 100
    val nbMonstres = 4 // Trois monstres, puis le boss final Crimson Basilisk
    val degatsHero = 18
    val maxFioles = 3
    val tauxCritique = 25
    val tauxButin = 15

    // Etape 1 : nom nullable, valeur par defaut, etat du heros.
    print("Nom du heros : ")
    val nom: String = readln().ifBlank { "Aventurier" }

    var fioles = maxFioles
    var vaincus = true
    var pvHero = pvMax

    println(
        """
    Bienvenue, $nom !

    Depuis des décennies, le terrible Crimson Basilisk et ses 
    acolytes plongent ce monde dans les ténèbres.
    Des royaumes sont tombés, des villages ont été réduits 
    en cendres, et tout espoir semblait perdu...

    Mais aujourd'hui, tout va changer.
    L'heure est venue de mettre fin à sa tyrannie !

    Arme-toi de courage, affronte les ténèbres et écris ta légende.

    Le destin de ce monde repose désormais entre tes mains,
    $nom... Ne le laisse pas sombrer !
    
    
""".trimIndent()
    )

    for (numero in 1..nbMonstres) {
        val monstre: String = when (numero) {
            1 -> "Gobelin"
            2 -> "Orc"
            3 -> "Troll"
            4 -> "Crimson Basilisk"
            else -> TODO("Ajouter un monstre")
        }
        var pvMonstre: Int = when (numero) {
            1 -> 40
            2 -> 50
            3 -> 60
            4 -> 200
            else -> TODO("Ajouter les PV du monstre")
        }
        val degatsMonstre: Int = when (numero) {
            1 -> 8
            2 -> 10
            3 -> 12
            4 -> 20
            else -> TODO("Ajouter les degats du monstre")
        }
        println("--- Monstre $numero/$nbMonstres : $monstre ---")

        // Etape 3 : combat.
        while (pvHero > 0 && pvMonstre > 0) {
            println("$nom : $pvHero/$pvMax PV | Fioles : $fioles/$maxFioles")
            println("$monstre : $pvMonstre PV")
            println("1. Attaquer\n2. Boire une fiole")
            when (lireChoix()) {
                1 -> {
                    if (chance(tauxCritique)) {
                        println("Coup critique !")
                        pvMonstre = attaquer(pvMonstre, degatsHero) {
                            it * 2
                        }
                    } else {
                        pvMonstre = attaquer(pvMonstre, degatsHero, ::degatsNormaux)
                    }
                }

                2 -> {
                    if (pvHero == pvMax) {
                        println("Votre HP est au max")
                        continue
                    } else if (fioles == 0) {
                        println("Aucune fioles n'est disponible")
                        continue
                    } else {
                        pvHero = soigner(pvHero)
                        fioles--
                    }
                }
            }
            if (pvMonstre > 0) {
                pvHero = attaquer(pvHero, degatsMonstre, ::degatsNormaux)
            }
        }
        if (pvMonstre <= 0) {
            println("Vous avez vaincu le $monstre !")
        }
        if (pvHero > 0) {
            pvHero = soigner(pvHero, 15)
            if (chance(tauxButin) && fioles < maxFioles) {
                fioles++
            }
        } else {
            vaincus = true
            break
        }
    }
    if(vaincus){
        println(
            """ 
$nom a été vaincu par le Crimson Basilisk... 
vous avez vaincu ${nbMonstres - 1} monstres sur $nbMonstres.
        """.trimMargin())
    }
    else{
        println("Félicitations, $nom ! Vous avez vaincu le Crimson Basilisk et ses acolytes !")
    }
}
