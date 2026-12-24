
package TP2

fun catalogue(): Array<Pokemon> = arrayOf(

    // Pokémon de type FEU
    PokemonFeu(11, "Charmander", Stats(40, 60, 30)),
    PokemonFeu(12, "Charmeleon", Stats(58, 64, 58)),
    PokemonFeu(13, "Growlithe", Stats(50, 65, 40)),
    PokemonFeu(14, "Ponyta", Stats(50, 85, 55)),
    PokemonFeu(15, "Magmar", Stats(65, 95, 57)),

    // Pokémon de type EAU
    PokemonEau(21, "Squirtle", Stats(55, 35, 60)),
    PokemonEau(22, "Wartortle", Stats(65, 63, 80)),
    PokemonEau(23, "Poliwag", Stats(45, 40, 55)),
    PokemonEau(24, "Krabby", Stats(30, 105, 90)),
    PokemonEau(25, "Seel", Stats(65, 45, 55)),

    // Pokémon de type PLANTE
    PokemonPlante(31, "Bulbasaur", Stats(70, 30, 45)),
    PokemonPlante(32, "Ivysaur", Stats(80, 62, 63)),
    PokemonPlante(33, "Bellsprout", Stats(50, 75, 35)),
    PokemonPlante(34, "Tangela", Stats(65, 55, 115)),
    PokemonPlante(35, "Chikorita", Stats(45, 49, 65)),

    // Pokémon de type ELECTRIQUE
    PokemonElectrique(41, "Pikachu", Stats(35, 45, 25)),
    PokemonElectrique(42, "Raichu", Stats(60, 90, 55)),
    PokemonElectrique(43, "Magnemite", Stats(25, 35, 70)),
    PokemonElectrique(44, "Voltorb", Stats(40, 30, 50)),
    PokemonElectrique(45, "Electabuzz", Stats(65, 83, 57)),

    // Pokémon de type ROCHE
    PokemonRoche(51, "Geodude", Stats(40, 80, 100)),
    PokemonRoche(52, "Graveler", Stats(55, 95, 115)),
    PokemonRoche(53, "Rhyhorn", Stats(80, 85, 95)),
    PokemonRoche(54, "Omanyte", Stats(35, 40, 100)),
    PokemonRoche(55, "Kabuto", Stats(30, 80, 90)),

    // Pokémon de type PSY
    PokemonPsy(61, "Abra", Stats(25, 20, 15)),
    PokemonPsy(62, "Kadabra", Stats(40, 35, 30)),
    PokemonPsy(63, "Espeon", Stats(65, 65, 60)),
    PokemonPsy(64, "Mewtwo", Stats(106, 110, 90)),
    PokemonPsy(65, "Mew", Stats(100, 100, 100))
)

// Fonction qui retourne l'identifiant du Pokémon suivant
fun idSuivant(id: Int): Int? = when (id) {
    11 -> 12
    21 -> 22
    31 -> 32
    41 -> 42
    51 -> 52
    61 -> 62
    else -> null
}
