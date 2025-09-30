import kotlin.random.Random

fun main() {
    val options = arrayOf("Камень", "Ножницы", "Бумага")
    var playerChoice: Int
    var computerChoice: Int

    while (true) {
        println("Выберите: 1 - Камень, 2 - Ножницы, 3 - Бумага")
        playerChoice = readLine()?.toIntOrNull() ?: continue

        if (playerChoice !in 1..3) {
            println("Неверный выбор. Пожалуйста, выберите 1, 2 или 3.")
            continue
        }

        computerChoice = Random.nextInt(1, 4)
        println("Компьютер выбрал: ${options[computerChoice - 1]}")

        when {
            playerChoice == computerChoice -> {
                println("Ничья! Попробуйте снова.")
            }
            (playerChoice == 1 && computerChoice == 2) ||
                    (playerChoice == 2 && computerChoice == 3) ||
                    (playerChoice == 3 && computerChoice == 1) -> {
                println("Вы выиграли!")
                break
            }
            else -> {
                println("Компьютер выиграл!")
                break
            }
        }
    }
}