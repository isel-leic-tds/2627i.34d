import pt.isel.tds.readWinner
import pt.isel.tds.trivial.Player
import kotlin.test.*

class readWinnerTests {
    @Test
    fun returnsAWhenInputIsA() {
        val sut = readWinner { "A" }
        assertEquals(Player.A, sut)
    }
    @Test
    fun returnsBWhenInputIsB() {
        val sut = readWinner { "B" }
        assertEquals(Player.B, sut)
    }
    @Test
    fun ignoresWhitespaces() {
        val sut = readWinner { "     B     " }
        assertEquals(Player.B, sut)
    }
    @Test
    fun ignoresCase() {
        val sut = readWinner { "     b     " }
        assertEquals(Player.B, sut)
    }
    @Test
    fun repromptUntilValidInput() {
        var callCounter = 0
        val sut = readWinner {
            if (++callCounter != 3) "invalid"
            else "B"
        }
        assertEquals(Player.B, sut)
    }
    @Test
    fun repromptUntilSingleLetter() {
        var callCounter = 0
        val sut = readWinner {
            if (++callCounter != 3) "asd"
            else "B"
        }
        assertEquals(Player.B, sut)
    }
}