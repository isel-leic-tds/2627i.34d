fun main() {

    var stk = emptyStack<Int>()
    stk = stk.push(1).push(2).push(3)
    var sum = 0
    //stk.forEach { sum += it }
    for (e in stk) sum += e
    /*

    for(x in y) action(x)
    ...
    val iter: Iterator<T> = y.iterator()
    while (iter.hasNext()) {
      val x: T = iter.next()
      action(x)
    }
     */
    println("sum = $sum")

    println("sum = ${stk.sum()}")
}