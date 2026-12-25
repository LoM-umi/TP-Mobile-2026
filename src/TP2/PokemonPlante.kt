package TP2

import kotlin.collections.copy

class PokemonPlante(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.PLANTE
    override fun recruter(): Pokemon = PokemonPlante(id, nom, stats.copy())
}
