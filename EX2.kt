package TP11

fun main() {
    val nombres = List(10) { (1..20).random() }

    val pairs = nombres.filter { it % 2 == 0 }
    val impairs = nombres.filter { it % 2 != 0 }
    val sup10 = nombres.filter { it > 10 }

    println("Liste initiale : $nombres")
    println("Pairs : $pairs")
    println("Impairs : $impairs")
    println("Supérieurs à 10 : $sup10")
}
