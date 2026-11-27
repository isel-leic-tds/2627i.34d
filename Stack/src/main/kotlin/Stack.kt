interface Stack<T> : Iterable<T> {
    val top: T
    fun push(elem: T): Stack<T>
    fun pop(): Pair<T,Stack<T>>
    fun isEmpty(): Boolean

    override operator fun iterator() = object : Iterator<T> {
        private var current = this@Stack
        override fun hasNext() = !current.isEmpty()
        override fun next() =
            if (current.isEmpty()) throw NoSuchElementException()
            else current.top.also {
                current = current.pop().second
            }
    }
}

object StackEmpty : Stack<Any> {
    override val top get() = throw NoSuchElementException("stack empty")
    override fun push(elem: Any) = StackNonEmpty(elem, this)
    override fun pop() = throw NoSuchElementException("stack empty")
    override fun isEmpty() = true
}
class StackNonEmpty<T>(
    val elem: T,
    val tail: Stack<T>
) : Stack<T> {
    override fun push(elem: T) = StackNonEmpty(elem, this)
    override val top: T get() = elem
    override fun isEmpty() = false
    override fun pop() = top to tail
}
@Suppress("UNCHECKED_CAST")
fun <T> emptyStack(): Stack<T> = StackEmpty as Stack<T>
fun <T> stackOf(vararg elems: T): Stack<T> =
    elems.fold(emptyStack<T>()) { stack, elem ->
        stack.push(elem)
    }
fun <T> Stack2(size: Int, init: (index: Int) -> T): Stack<T> {
    var stack = emptyStack<T>()
    repeat(size) {
        stack = stack.push(init(it))
    }
    return stack
}

fun <T> Stack(size: Int, init: (index: Int) -> T): Stack<T> =
    (0..<size).fold(emptyStack<T>()) {stk, index ->
        stk.push(init(index))
    }

fun main() {

    //var stack = emptyStack<Int>()
    //var stack: Stack<Int> = emptyStack()
    //var stack = stackOf(1, 2, 3)
    var stack = Stack(10) { 2 * it}
    stack = stack.push(3).push(4).push(5)

    var sum = 0
    stack.forEach { sum += it }
    println("sum = $sum")

    sum = 0
    for(e in stack) sum += e
    println("sum = $sum")

    println(stack.sum())

    while(!stack.isEmpty()) {
        val (elem, newStack) = stack.pop()
        println("$elem")
        stack = newStack
    }
}