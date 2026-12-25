package TP2

abstract class Pokemon(val id: Int, val nom: String, val stats: Stats) : Evolutif {

    abstract fun type(): Type

    abstract fun recruter(): Pokemon

    override fun evoluer(source: Array<Pokemon>): Pokemon? {
        val nouvelId = idSuivant(id)
        if (nouvelId == null) return null

        for (p in source) {
            if (p.id == nouvelId) return p.recruter()
        }
        return null
    }
}

class PokemonFeu(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {

    override fun type(): Type {
        return Type.FEU
    }

    override fun recruter(): Pokemon {
        return PokemonFeu(id, nom, stats.copy())
    }
}

class PokemonEau(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {

    override fun type(): Type {
        return Type.EAU
    }

    override fun recruter(): Pokemon {
        return PokemonEau(id, nom, stats.copy())
    }
}


class PokemonPlante(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {

    override fun type(): Type {
        return Type.PLANTE
    }

    override fun recruter(): Pokemon {
        return PokemonPlante(id, nom, stats.copy())
    }
}


class PokemonElectrique(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {

    override fun type(): Type {
        return Type.ELECTRIQUE
    }

    override fun recruter(): Pokemon {
        return PokemonElectrique(id, nom, stats.copy())
    }
}


class PokemonRoche(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {

    override fun type(): Type {
        return Type.ROCHE
    }

    override fun recruter(): Pokemon {
        return PokemonRoche(id, nom, stats.copy())
    }
}

class PokemonPsy(id: Int, nom: String, stats: Stats) : Pokemon(id, nom, stats) {

    override fun type(): Type {
        return Type.PSY
    }

    override fun recruter(): Pokemon {
        return PokemonPsy(id, nom, stats.copy())
    }
}
