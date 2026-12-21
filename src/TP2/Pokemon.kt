package TP2
abstract class Pokemon(
    val id: Int,
    val nom: String,
    val stats: Stats
) : Evolutif {

    abstract fun type(): Type
    abstract fun recruter(): Pokemon

    // Implémentation de l'étape 06
    override fun evoluer(source: Array<Pokemon>): Pokemon? {
        val prochainId = idSuivant(this.id) ?: return null
        val modeleEvolution = chercher(source, prochainId) ?: return null
        return modeleEvolution.recruter()
    }
}