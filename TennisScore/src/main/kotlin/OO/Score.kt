package pt.isel.tds.OO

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

interface Score {
    val isGame: Boolean get() = false
    fun next(winner: Player): Score
}

private class Game(val winner: Player) : Score {

    override val isGame: Boolean get() = true
    override fun next(winner: Player): Score = error("Game is already over")
    override fun toString(): String = "Game $winner"
}

private object Deuce : Score {
    override fun next(winner: Player) = Advantage(winner)
    override fun toString(): String = "Deuce"
}

private class Advantage(val player: Player) : Score {

    override fun next(winner: Player) =
        if (winner == player) Game(winner)
        else Deuce
    override fun toString(): String = "Advantage $player"
}

private class Forty(val player: Player, val pointsOther: Points) : Score {
    override fun next(winner: Player): Score = when {
        winner == player -> Game(player)
        pointsOther == Points.THIRTY -> Deuce
        else -> Forty(player, pointsOther.next())
    }
    override fun toString(): String =
        if (player == Player.A) "40 - $pointsOther"
        else "$pointsOther - 40"
}

private class ByPoints(val pointsA: Points, val pointsB: Points) : Score {
    private fun pointsOf(player: Player) =
        if (player == Player.A) pointsA else pointsB

    override fun next(winner: Player): Score = when {
        pointsOf(winner) == Points.THIRTY -> Forty(winner, pointsOf(winner.other()))
        winner == Player.A -> ByPoints(pointsA.next(), pointsB)
        else -> ByPoints(pointsA, pointsB.next())
    }
    override fun toString(): String = "$pointsA - $pointsB"
}

val InitialScore = ByPoints(Points.LOVE, Points.LOVE) as Score