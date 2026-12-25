package TP2

import kotlin.collections.copy

class PokemonRoche(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.ROCHE
    override fun recruter(): Pokemon = PokemonRoche(id, nom, stats.copy())
}
