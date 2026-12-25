package TP2

import kotlin.collections.copy

class PokemonPsy(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.PSY
    override fun recruter(): Pokemon = PokemonPsy(id, nom, stats.copy())
}
