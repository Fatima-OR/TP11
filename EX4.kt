fun main() {
    val estPair = fun(n: Int): Boolean {
        return n % 2 == 0
    }

    val nombres = listOf(4, 7, 10, 13, 22)

    for (n in nombres) {
        if (estPair(n)) println("$n est pair")
        else println("$n est impair")
    }
}
