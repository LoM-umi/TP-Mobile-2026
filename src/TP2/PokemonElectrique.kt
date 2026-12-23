#!/usr/bin/env kotlin


package TP2

class PokemonElectrique(
    id: Int,
    nom: String,
    stats: Stats
) : Pokemon(id, nom, stats) {

    override fun type(): Type = Type.ELECTRIQUE

    override fun recruter(): Pokemon {
        return PokemonElectrique(
            id,
            nom,
            Stats(stats.pv, stats.attaque, stats.defense)
        )
    }
}
