package pt.isel.tds.trivial

enum class Player {
    A, B;
    fun other() = if (this == A) B else A
}

fun String.toPlayerOrNull(): Player? = Player.entries.firstOrNull { it.name == this}
fun String.toPlayer(): Player = requireNotNull(toPlayerOrNull())

enum class Points(val value: Int) {
    LOVE(0), FIFTEEN(15), THIRTY(30), FORTY(40), GAME(45);
    override fun toString() = value.toString()
}

private fun Points.next() = Points.entries[ordinal + 1]

class Score(val pointsA: Points, val pointsB: Points) {

    val isGame: Boolean get() =
        (pointsA == Points.GAME && pointsB < Points.FORTY) || (pointsB == Points.GAME && pointsA < Points.FORTY)
    private val isDeuce: Boolean get() =
        pointsA == Points.FORTY && pointsB == Points.FORTY
    private val isAdvantage: Boolean get() =
        (pointsA == Points.GAME && pointsB == Points.FORTY) || (pointsB == Points.GAME && pointsA == Points.FORTY)
    private val playerWith45 get() = when {
        pointsA == Points.GAME -> Player.A
        pointsB == Points.GAME -> Player.B
        else -> error("Invalid Score")
    }
    override fun toString(): String = when {
        isGame -> "Game $playerWith45"
        isDeuce -> "Deuce"
        isAdvantage -> "Advantage $playerWith45"
        else -> "$pointsA - $pointsB"
    }
    fun next(winner: Player): Score = when {
        isGame -> error("Game is already over")
        isAdvantage ->
            if (winner != playerWith45) Score(Points.FORTY, Points.FORTY)
            else
                if (winner == Player.A) Score(Points.GAME, Points.LOVE)
                else Score(Points.LOVE, Points.GAME)
        winner == Player.A -> Score(pointsA.next(), pointsB)
        else -> Score(pointsA, pointsB.next())
    }
}


val InitialScore = Score(Points.LOVE, Points.LOVE)