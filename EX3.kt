package TP11

fun main() {
    val nombres = listOf(10, 20, 30, 40, 50, 60)

    val somme = fun(liste: List<Int>): Int {
        var total = 0
        for (n in liste) total += n
        return total
    }

    println("Somme des éléments : ${somme(nombres)}")
}
