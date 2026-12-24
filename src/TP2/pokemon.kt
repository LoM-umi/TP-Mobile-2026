
package TP2
abstract class Pokemon(
    val id: Int,
    val nom: String,
    val stats: Stats
) : Evolutif {

    abstract fun type(): Type

    abstract fun recruter(): Pokemon

    override fun evoluer(source: Array<Pokemon>): Pokemon? {
        val nouvelId = idSuivant(id)

        if (nouvelId == null) {
            return null
        }

        val evolution = source.find { it.id == nouvelId }

        return evolution?.recruter()
    }
}
