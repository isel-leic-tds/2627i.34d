package pt.isel.tds

import pt.isel.tds.trivial.*

fun readWinner(input: ()->String = ::readln): Player {

    do {
        print("Winner A or B: ")
        val trimmedInput = input().trim().uppercase()
        if (trimmedInput.length == 1)
            return trimmedInput.toPlayerOrNull() ?: continue
    } while(true)

}

fun main() {
    var score : Score = InitialScore
    while(true) {
        println(score)
        if (score.isGame) break
        score = score.next(readWinner())
    }
}
