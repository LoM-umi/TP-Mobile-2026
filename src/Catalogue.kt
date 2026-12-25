fun idSuivant(id: Int): Int? = when (id) {
    11 -> 12
    21 -> 22
    31 -> 32
    41 -> 42
    51 -> 52
    61 -> 62
    else -> null
}

val catalogue: Array<Pokemon> = arrayOf(
    // FEU (5 Pokémon)
    PokemonFeu(11, "Charmander", Stats(40, 60, 30)),
    PokemonFeu(12, "Charmeleon", Stats(58, 74, 48)),
    PokemonFeu(13, "Vulpix", Stats(38, 41, 40)),
    PokemonFeu(14, "Growlithe", Stats(55, 70, 45)),
    PokemonFeu(15, "Ponyta", Stats(50, 85, 55)),

    // EAU (5 Pokémon)
    PokemonEau(21, "Squirtle", Stats(55, 35, 60)),
    PokemonEau(22, "Wartortle", Stats(65, 50, 75)),
    PokemonEau(23, "Psyduck", Stats(50, 52, 48)),
    PokemonEau(24, "Poliwag", Stats(40, 50, 40)),
    PokemonEau(25, "Tentacool", Stats(40, 40, 35)),

    // PLANTE (5 Pokémon)
    PokemonPlante(31, "Bulbasaur", Stats(70, 30, 45)),
    PokemonPlante(32, "Ivysaur", Stats(80, 45, 60)),
    PokemonPlante(33, "Oddish", Stats(45, 50, 55)),
    PokemonPlante(34, "Bellsprout", Stats(50, 75, 35)),
    PokemonPlante(35, "Exeggcute", Stats(60, 40, 80)),

    // ELECTRIQUE (5 Pokémon)
    PokemonElectrique(41, "Pikachu", Stats(35, 55, 40)),
    PokemonElectrique(42, "Raichu", Stats(60, 90, 55)),
    PokemonElectrique(43, "Magnemite", Stats(25, 35, 70)),
    PokemonElectrique(44, "Voltorb", Stats(40, 30, 50)),
    PokemonElectrique(45, "Electabuzz", Stats(65, 83, 57)),

    // ROCHE (5 Pokémon)
    PokemonRoche(51, "Geodude", Stats(40, 80, 100)),
    PokemonRoche(52, "Graveler", Stats(55, 95, 115)),
    PokemonRoche(53, "Onix", Stats(35, 45, 160)),
    PokemonRoche(54, "Rhyhorn", Stats(80, 85, 95)),
    PokemonRoche(55, "Omanyte", Stats(35, 40, 100)),

    // PSY (5 Pokémon)
    PokemonPsy(61, "Abra", Stats(25, 20, 15)),
    PokemonPsy(62, "Kadabra", Stats(40, 35, 30)),
    PokemonPsy(63, "Drowzee", Stats(60, 48, 45)),
    PokemonPsy(64, "Slowpoke", Stats(90, 65, 65)),
    PokemonPsy(65, "Mr. Mime", Stats(40, 45, 65))
)
