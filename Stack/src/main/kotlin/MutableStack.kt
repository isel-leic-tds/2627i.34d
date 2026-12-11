// MutableStack com Mutable List

class MutableStack<T> {

    private class Node<E>(val elem: E, var next: Node<E>?)
    private var topElementOrNull: Node<T>? = null
    private val topElement: Node<T>
        get() = topElementOrNull ?: throw NoSuchElementException("Stack is empty")

    fun push(elem: T) {
       topElementOrNull = Node(elem, topElementOrNull)
    }
    fun pop(): T = top.also { topElementOrNull = topElementOrNull?.next }
    fun isEmpty() = topElementOrNull == null
    val top: T get() = topElement.elem
}