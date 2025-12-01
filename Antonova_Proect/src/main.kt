
fun main() {
    println("=== Угадай страну по столице ===")
    println("Правила: вам показывается столица, введите страну.")
    println("Для выхода введите 'выход', для подсказки - 'помощь'")
    println("-".repeat(40))

    val questions = listOf(
        "Россия" to "Москва", "Франция" to "Париж",
        "Германия" to "Берлин", "Италия" to "Рим",
        "Испания" to "Мадрид", "Великобритания" to "Лондон",
        "США" to "Вашингтон", "Китай" to "Пекин",
        "Япония" to "Токио", "Канада" to "Оттава",
        "Бразилия" to "Бразилиа", "Индия" to "Нью-Дели",
        "Австралия" to "Канберра", "Мексика" to "Мехико",
        "Южная Корея" to "Сеул"
    )

    val shuffled = questions.shuffled()
    var score = 0
    var hints = 0

    for ((index, q) in shuffled.withIndex()) {
        val (country, capital) = q

        println("\nВопрос ${index + 1}/${questions.size}")
        println("Столица: $capital")
        print("Страна: ")

        while (true) {
            val answer = readln().trim()

            when {
                answer.equals("выход", true) -> {
                    println("\nИгра завершена.")
                    showResults(score, index + 1, hints)
                    return
                }
                answer.equals("помощь", true) -> {
                    val hint = when (country.length) {
                        in 1..5 -> "Короткое название (${country.length} букв)"
                        in 6..8 -> "Среднее название (${country.length} букв)"
                        else -> "Длинное название (${country.length} букв)"
                    }
                    println("💡 Подсказка: $hint")
                    hints++
                    print("Попробуйте еще: ")
                    continue
                }
                answer.equals(country, true) -> {
                    println("Верно!")
                    score++
                    break
                }
                else -> {
                    if (answer.isNotEmpty() &&
                        country.lowercase().startsWith(answer.lowercase().take(3))) {
                        println("Близко! Попробуйте еще раз")
                        print("Страна: ")
                        continue
                    }
                    println("Неверно. Правильно: $country")
                    break
                }
            }
        }
    }

    showResults(score, questions.size, hints)
}

fun showResults(correct: Int, total: Int, hints: Int) {
    println("\n" + "=".repeat(40))
    println("ИТОГИ ВИКТОРИНЫ")
    println("=".repeat(40))

    if (total > 0) {
        val percentage = correct * 100 / total

        println("Правильных ответов: $correct из $total")
        println("Процент успеха: $percentage%")
        println("Использовано подсказок: $hints")

        val grade = when (percentage) {
            in 90..100 -> "Отлично!"
            in 70..89 -> "Хорошо!"
            in 50..69 -> "Неплохо"
            in 30..49 -> "Могло быть лучше"
            else -> "Попробуйте еще раз!"
        }

        println("\nОценка: $grade")
    }

    println("\nСпасибо за игру!")
    println("Хотите сыграть еще? (да/нет)")

    if (readln().equals("да", true)) {
        main()
    } else {
        println("До новых встреч!")
    }
}