package TP2

import kotlin.collections.copy

class PokemonElectrique(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.ELECTRIQUE
    override fun recruter(): Pokemon = PokemonElectrique(id, nom, stats.copy())
}
