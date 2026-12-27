#!/usr/bin/env kotlin


package TP2

class PokemonPsy(
    id: Int,
    nom: String,
    stats: Stats
) : Pokemon(id, nom, stats) {

    override fun type(): Type = Type.PSY

    override fun recruter(): Pokemon {
        return PokemonPsy(
            id,
            nom,
            Stats(stats.pv, stats.attaque, stats.defense)
        )
    }
}