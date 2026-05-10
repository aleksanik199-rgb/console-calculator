package Project
import kotlin.math.sqrt

fun main() {
    var a: Double
    var b: Double

    while (true) {
        println("Выберите действие для решения")
        println("1 - Сложение")
        println("2 - Вычитание")
        println("3 - Умножение")
        println("4 - Деление")
        println("5 - Квадратный корень")
        println("6 - Выход")

        print("Введите выбранное значение: ")
        val choice = readln().toInt()

        when (choice) {
            1 -> {
                print("Введите число a: ")
                a = readln().toDouble()
                print("Введите число b: ")
                b = readln().toDouble()
                println("Ответ: ${a + b}")
            }
            2 -> {
                print("Введите число a: ")
                a = readln().toDouble()
                print("Введите число b: ")
                b = readln().toDouble()
                println("Ответ: ${a - b}")
            }
            3 -> {
                print("Введите число a: ")
                a = readln().toDouble()
                print("Введите число b: ")
                b = readln().toDouble()
                println("Ответ: ${a * b}")
            }
            4 -> {
                print("Введите число a: ")
                a = readln().toDouble()
                print("Введите число b: ")
                b = readln().toDouble()
                if (b == 0.0) {
                    println("Ошибка: деление на 0")
                } else {
                    println("Ответ: ${a / b}")
                }
            }
            5 -> {
                print("Введите число: ")
                a = readln().toDouble()
                if (a < 0){
                    println("Ошибка: корень из отрицательного числа")
                } else {
                    println("Ответ: ${sqrt(a)}")
                }
            }
            6 -> {
                println("До свидания!")
                break
            }
            else -> {
                println("Ошибка ввода")
            }
        }
    }
}