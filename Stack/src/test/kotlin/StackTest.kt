import kotlin.test.*

class StackTest {
    @Test fun `empty stack conditions`() {
        val sut = emptyStack<Int>()
        assertTrue(sut.isEmpty())
        assertFailsWith<NoSuchElementException> { sut.top }
        assertFailsWith<NoSuchElementException> { sut.pop() }
    }

    @Test fun `not empty stack conditions`() {
        var sut = emptyStack<String>()
        sut = sut.push("A")
        assertFalse(sut.isEmpty())
        assertEquals("A", sut.top)
        val (elem, newSut) = sut.pop()
        assertEquals("A", elem)
        assertTrue(newSut.isEmpty())
    }

    @Test fun `stack operations`() {
        val stk = emptyStack<Char>().push('A').push('B').push('C')
        assertEquals('C', stk.top)
        val (elem, newStk) = stk.pop()
        assertEquals('B', newStk.top)
        val (elem2, newStk2) = newStk.pop()
        assertEquals('A', newStk2.top)
    }
}