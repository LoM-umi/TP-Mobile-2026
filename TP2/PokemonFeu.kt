#!/usr/bin/env kotlin


package TP2

class PokemonFeu(
    id: Int,
    nom: String,
    stats: Stats
) : Pokemon(id, nom, stats) {

    override fun type(): Type = Type.FEU

    override fun recruter(): Pokemon {
        return PokemonFeu(
            id,
            nom,
            Stats(stats.pv, stats.attaque, stats.defense)
        )
    }
}
