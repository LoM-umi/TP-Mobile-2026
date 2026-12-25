package TP2

abstract class Pokemon(
    val id: Int,
    val nom: String,
    val stats: Stats
) : Evolutif {

    abstract fun type(): Type

    abstract fun recruter(): Pokemon

    override fun evoluer(source: Array<Pokemon>): Pokemon? {
        val nouvelId = idSuivant(id) ?: return null

        val pokemonSuivant = source.firstOrNull {
            it.id == nouvelId
        }

        return pokemonSuivant?.recruter()
    }
}
