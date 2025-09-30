package TP11

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

fun main() {
    val nb1 = 10
    val nb2 = 5

    println("Addition : ${calculate(nb1, nb2) { x, y -> x + y }}")
    println("Soustraction : ${calculate(nb1, nb2) { x, y -> x - y }}")
    println("Multiplication : ${calculate(nb1, nb2) { x, y -> x * y }}")
}
