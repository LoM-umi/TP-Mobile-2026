package TP3.exercice3

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class Match {
    private val _score = MutableStateFlow(Score())
    val score: StateFlow<Score> = _score.asStateFlow()

    fun butDomicile() {
        _score.update { it.copy(domicile = it.domicile + 1) }
    }

    fun butExterieur() {
        _score.update { it.copy(exterieur = it.exterieur + 1) }
    }

    fun reinitialiser() {
        _score.update { it.copy(domicile = 0, exterieur = 0) }
    }
}