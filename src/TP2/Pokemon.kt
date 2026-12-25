package TP2

abstract class Pokemon(val id: Int, val nom: String, val stats: Stats) : Evolutif {
    abstract fun type(): Type
    abstract fun recruter(): Pokemon

    override fun evoluer(source: Array<Pokemon>): Pokemon? {
        val suivant = idSuivant(id)
        for (p in source) {
            if (p.id == suivant) return p.recruter()
        }
        return null
    }
}
