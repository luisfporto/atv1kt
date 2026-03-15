package cm.exer_1

fun main() {
    // a) Using IntArray constructor
    val quadA = IntArray(50) { i -> (i + 1) * (i + 1) }
    println("a) IntArray:")
    println(quadA.joinToString(", "))

    // b) Using a range and map()
    val quadB = (1..50).map { it * it }
    println("\nb) Range and map():")
    println(quadB.joinToString(", "))

    // c) Using Array constructor
    val quadC = Array(50) { i -> (i + 1) * (i + 1) }
    println("\nc) Array constructor:")
    println(quadC.joinToString(", "))
}