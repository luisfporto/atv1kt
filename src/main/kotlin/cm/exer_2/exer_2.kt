package cm.exer_2

fun main() {
    try {

        print("Introduza o primeiro número: ")
        val num1 = readln().toInt()

        print("Introduza o segundo número: ")
        val num2 = readln().toInt()

        println("\nEscolha a operação:")
        println("1 - Soma")
        println("2 - Subtração")
        println("3 - Multiplicação")
        println("4 - Divisão")
        println("5 - AND lógico")
        println("6 - OR lógico")
        println("7 - NOT lógico")
        println("8 - Shift left")
        println("9 - Shift right")

        print("Opção: ")
        val opcao = readln().toInt()

        when (opcao) {
            1 -> {
                val resVar = num1 + num2
                println("Resultado: $num1 + $num2 = $resVar")
                println("Hexadecimal: ${resVar.toString(16)}")
                println("Booleano: ${resVar != 0}")
            }

            2 -> {
                val resVar = num1 - num2
                println("Resultado: $num1 - $num2 = $resVar")
                println("Hexadecimal: ${resVar.toString(16)}")
                println("Booleano: ${resVar != 0}")
            }

            3 -> {
                val resVar = num1 * num2
                println("Resultado: $num1 * $num2 = $resVar")
                println("Hexadecimal: ${resVar.toString(16)}")
                println("Booleano: ${resVar != 0}")
            }

            4 -> {
                if (num2 == 0) {
                    println("Erro: divisão por zero.")
                } else {
                    val resVar = num1.toDouble() / num2.toDouble()
                    println("Resultado: $num1 / $num2 = %.2f".format(resVar))
                    println("Booleano: ${resVar != 0.0}")
                }
            }

            5 -> {
                val resVar = (num1 != 0) && (num2 != 0)
                println("Resultado booleano: $resVar")
            }

            6 -> {
                val resVar = (num1 != 0) || (num2 != 0)
                println("Resultado booleano: $resVar")
            }

            7 -> {
                val resVar = !(num1 != 0)
                println("NOT do primeiro número: $resVar")
            }

            8 -> {
                val resVar = num1 shl num2
                println("Resultado: $num1 shl $num2 = $resVar")
                println("Hexadecimal: ${resVar.toString(16)}")
                println("Booleano: ${resVar != 0}")
            }

            9 -> {
                val resVar = num1 shr num2
                println("Resultado: $num1 shr $num2 = $resVar")
                println("Hexadecimal: ${resVar.toString(16)}")
                println("Booleano: ${resVar != 0}")
            }

            else -> println("Opção inválida.")
        }

    } catch (e: NumberFormatException) {
        println("Erro: introduziu um valor inválido.")
    } catch (e: Exception) {
        println("Erro: ${e.message}")
    }
}