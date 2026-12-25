package TP2

import kotlin.collections.copy

class PokemonFeu(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.FEU
    override fun recruter(): Pokemon = PokemonFeu(id, nom, stats.copy())
}
