package cm.exer_3

fun main() {
    val heights = generateSequence(100.0) { heightsBefore ->
        heightsBefore * 0.6
    }
        .drop(1)
        .filter { it >= 1.0 }
        .take(15)
        .toList()

    println("Alturas dos ressaltos:")
    heights.forEachIndexed { index, height ->
        println("Ressalto ${index + 1}: %.2f m".format(height))
    }
}