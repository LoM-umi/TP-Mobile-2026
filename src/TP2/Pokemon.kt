package TP2

enum class Type { FEU, EAU, PLANTE, ELECTRIQUE, ROCHE, PSY }

class Stats(var pv: Int, val attaque: Int, val defense: Int)

abstract class Pokemon(val id: Int, val nom: String, val stats: Stats) {
    abstract fun type(): Type
}

class PokemonFeu(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type() = Type.FEU
}

class PokemonEau(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type() = Type.EAU
}

class PokemonPlante(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type() = Type.PLANTE
}

class PokemonElectrique(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type() = Type.ELECTRIQUE
}

class PokemonRoche(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type() = Type.ROCHE
}

class PokemonPsy(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type() = Type.PSY
}