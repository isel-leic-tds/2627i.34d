package pt.isel.tds.PM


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

sealed class Score {
    override fun toString() = when(this) {
        is Game -> "Game $winner"
        is Deuce -> "Deuce"
        is Advantage -> "Advantage $player"
        is Forty ->
            if (player == Player.A) "40 - $pointsOther" else "$pointsOther - 40"
        is ByPoints -> "$pointsA - $pointsB"
    }
}

private class Game(val winner: Player) : Score()
private object Deuce : Score()
private class Advantage(val player: Player) : Score()
private class Forty(val player: Player, val pointsOther: Points) : Score()
private class ByPoints(val pointsA: Points, val pointsB: Points) : Score()

val Score.isGame get() = this is Game

fun Score.next(winner: Player): Score = when(this) {
    is Game -> error("Game is already over")
    is Deuce -> Advantage(winner)
    is Advantage -> if (winner == player) Game(winner) else Deuce
    is Forty -> when {
        winner == player -> Game(winner)
        pointsOther == Points.THIRTY -> Deuce
        else -> Forty(player, pointsOther.next())
    }
    is ByPoints -> when {
        pointsOf(winner) == Points.THIRTY ->
            Forty(winner, pointsOf(winner.other()))
        winner == Player.A -> ByPoints(pointsA.next(), pointsB)
        else -> ByPoints(pointsA, pointsB.next())
    }
}

private fun ByPoints.pointsOf(player: Player) =
    if (player == Player.A) pointsA else pointsB

val InitialScore = ByPoints(Points.LOVE, Points.LOVE) as Score
