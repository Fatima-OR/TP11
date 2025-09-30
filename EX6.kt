package TP11

class NegativeNumberException(message: String) : Exception(message)

fun convertToInt(input: String): Int {
    return try {
        val number = input.toInt()
        if (number < 0) throw NegativeNumberException("Nombre négatif non autorisé")
        number
    } catch (e: NumberFormatException) {
        println("Erreur : Format non valide")
        0
    } catch (e: NegativeNumberException) {
        println("Erreur : ${e.message}")
        0
    }
}

fun main() {
    println(convertToInt("25"))    // valide
    println(convertToInt("-10"))   // négatif
    println(convertToInt("abc"))   // non valide
}
