import pt.isel.tds.OO.*
import kotlin.test.*

fun Score.next(sequence: String) =
   sequence.fold(this) { score, winner ->
       score.next(winner.toString().toPlayer())
   }

class ScoreTests {

        @Test
        fun `InitialScore conditions`() {
            val sut = InitialScore
            assertEquals("0 - 0", sut.toString())
            assertEquals(false, sut.isGame)
        }

    @Test
    fun `InitialScore next`() {
        val sut = InitialScore.next(Player.A)
        assertEquals("15 - 0", sut.toString())
        assertEquals(false, sut.isGame)
    }
    @Test
    fun `Deuce conditions`() {
        val sut = InitialScore.next("ABABAB")
        assertEquals("Deuce", sut.toString())
        assertEquals(false, sut.isGame)
    }

    @Test
    fun `Score sequence`() {
        var sut = InitialScore
        val expectedOutput = listOf(
            "15 - 0", "30 - 0", "40 - 0", "Game A"
        )
        expectedOutput.forEach {
            sut = sut.next(Player.A)
            assertEquals(it, sut.toString())
        }
    }

    @Test
    fun `Game conditions`() {
        val sut = InitialScore.next("AAAA")
        assertEquals("Game A", sut.toString())
        assertEquals(true, sut.isGame)
    }

    @Test
    fun `Deuce to Advantage`() {
        val sut = InitialScore.next("ABABAB")
        assertEquals("Advantage A", sut.next(Player.A).toString())
        assertEquals("Advantage B", sut.next(Player.B).toString())
    }
    @Test
    fun `Advantage to Deuce`() {
        val sut = InitialScore.next("ABABABA")
        assertEquals("Deuce", sut.next(Player.B).toString())
    }
    @Test
    fun `Advantage to Game`() {
        val sut = InitialScore.next("ABABABA")
        assertEquals("Game A", sut.next(Player.A).toString())
    }

}