#!/usr/bin/env kotlin


package TP2

class PokemonRoche(
    id: Int,
    nom: String,
    stats: Stats
) : Pokemon(id, nom, stats) {

    override fun type(): Type = Type.ROCHE

    override fun recruter(): Pokemon {
        return PokemonRoche(
            id,
            nom,
            Stats(stats.pv, stats.attaque, stats.defense)
        )
    }
}
