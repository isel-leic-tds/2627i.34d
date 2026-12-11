interface Stack<T> : Iterable<T> {

    val top: T
    fun push(elem: T): Stack<T>
    fun pop(): Pair<T,Stack<T>>
    fun isEmpty(): Boolean

    override operator fun iterator() = object: Iterator<T> {
        private var current = this@Stack
        override fun hasNext() = !current.isEmpty()
        override fun next(): T =
            if (current.isEmpty()) throw NoSuchElementException()
            else current.top.also { current = current.pop().second }
    }
}

class StackEmpty<T> : Stack<T> {
    override val top : T get() = throw NoSuchElementException("Empty stack")
    override fun push(elem: T) = StackNonEmpty(elem, this)
    override fun pop(): Pair<T,Stack<T>> = throw NoSuchElementException("Empty stack")
    override fun isEmpty() = true
}
class StackNonEmpty<T>(
    val elem: T,
    val tail: Stack<T>
) : Stack<T> {
    override val top: T get() = elem
    override fun push(elem: T) = StackNonEmpty(elem, this)
    override fun pop(): Pair<T,Stack<T>> = elem to tail
    override fun isEmpty() = false
}

fun <T> emptyStack(): Stack<T> = StackEmpty<T>()
