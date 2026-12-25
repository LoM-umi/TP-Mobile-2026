package TP2

class PokemonPlante(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {
    override fun type(): Type = Type.PLANTE
    override fun recruter(): Pokemon = PokemonPlante(id, nom, Stats(stats.pv, stats.attaque, stats.defense))
}