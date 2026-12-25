package TP2

class PokemonEau(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.EAU
    override fun recruter(): Pokemon = PokemonEau(id, nom, Stats(stats.pv, stats.attaque, stats.defense))
}