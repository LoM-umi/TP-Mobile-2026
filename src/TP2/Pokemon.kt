#!/usr/bin/env kotlin


package TP2

abstract class Pokemon(
    val id: Int,
    val nom: String,
    val stats: Stats
) : Evolutif {

    abstract fun type(): Type

    abstract fun recruter(): Pokemon

    override fun evoluer(source: Array<Pokemon>): Pokemon? {
        val prochainId = idSuivant(id) ?: return null

        val prochainPokemon = source.firstOrNull {
            it.id == prochainId
        }

        return prochainPokemon?.recruter()
    }
}
