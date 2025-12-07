package sh.carson.day2

import sh.carson.*

fun main() = benchmark {
    val input = input(day = 2).longs(minusSign = false).chunked(2)
    input.sumOf { (a, b) -> (a..b).sumOf { x ->
        val s = x.toString()
        (2..s.length).firstOrNull { n ->
            if (s.length % n == 0) {
                (0 until n).map { idx ->
                    s.substring(s.length / n * idx, s.length / n * (idx + 1))
                }.allEqual()
            } else false
        }?.let { x } ?: 0
    } }.prin()
}
