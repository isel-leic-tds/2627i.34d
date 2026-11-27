package pt.isel.tds.trivial

enum class Player {
    A, B;
    fun other() = if (this == A) B else A
}

fun String.toPlayerOrNull(): Player? = Player.entries.firstOrNull { it.name == this}
fun String.toPlayer(): Player = requireNotNull(toPlayerOrNull())

private val ValidPoints = listOf(0, 15, 30, 40, 45)

class Score(val pointsA: Int, val pointsB: Int) {

    init {
        require(pointsA in ValidPoints && pointsB in ValidPoints)
    }

    val isGame: Boolean get() =
        (pointsA == 45 && pointsB < 40) || (pointsB == 45 && pointsA < 40)
    private val isDeuce: Boolean get() =
        pointsA == 40 && pointsB == 40
    private val isAdvantage: Boolean get() =
        (pointsA == 45 && pointsB == 40) || (pointsB == 45 && pointsA == 40)
    private val playerWith45 get() = when {
        pointsA == 45 -> Player.A
        pointsB == 45 -> Player.B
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
            if (winner != playerWith45) Score(40, 40)
            else
                if (winner == Player.A) Score(45, 0)
                else Score(0, 45)
        winner == Player.A -> Score(pointsA.next(), pointsB)
        else -> Score(pointsA, pointsB.next())
    }
}

private fun Int.next() = ValidPoints[ValidPoints.indexOf(this) + 1]
val InitialScore = Score(0, 0)