package pt.isel.tds.FP


enum class Player {
    A, B;
    fun other() = if (this == A) B else A
}

fun String.toPlayerOrNull(): Player? = Player.entries.firstOrNull { it.name == this}
fun String.toPlayer(): Player = requireNotNull(toPlayerOrNull())

enum class Points(val value: Int) {
    LOVE(0), FIFTEEN(15), THIRTY(30);
    override fun toString() = value.toString()
}

private fun Points.next() = Points.entries[ordinal + 1]


class Score(
    val placard : String,
    val isGame: Boolean = false,
    val next: (Player) -> Score
) {
    override fun toString(): String = placard
}

private fun game(winner: Player): Score = Score(
    placard = "Game $winner",
    isGame = true,
    next = { error("Game is already over") }
)

private fun advantage(player: Player): Score = Score(
    placard = "Advantage $player",
    next = { winner ->
        if (winner == player) game(winner)
        else deuce()
    }
)
private fun deuce(): Score = Score(
    placard = "Deuce",
    next = { winner ->
        advantage(winner)
    }
)

private fun forty(player: Player, pointsOther: Points): Score = Score(
    placard = if (player == Player.A) "40 - $pointsOther" else "$pointsOther - 40",
    next = { winner ->
        when {
            winner == player -> game(winner)
            pointsOther == Points.THIRTY -> deuce()
            else -> forty(player, pointsOther.next())
        }
    }
)
private fun byPoints(pointsA: Points, pointsB: Points): Score = Score(
    placard = "$pointsA - $pointsB",
    next = { winner ->
        fun pointsOf(player: Player) =
            if (player == Player.A) pointsA else pointsB
        when {
            pointsOf(winner) == Points.THIRTY ->
                forty(winner, pointsOf(winner.other()))
            winner == Player.A -> byPoints(pointsA.next(), pointsB)
            else -> byPoints(pointsA, pointsB.next())
        }
    }
)

val InitialScore = byPoints(Points.LOVE, Points.LOVE)

