package sh.carson.day3

import sh.carson.*


fun main() = benchmark {
    fun String.best(n: Int): String = if(n == 0) "" else {
        val num = dropLast(n - 1).max()
        "" + num + substring(indexOf(num) + 1).best(n - 1)
    }
    input(day = 3).lines().sumOf { it.best(12).toLong() }.print_u()
}

