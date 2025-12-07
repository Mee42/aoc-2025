package sh.carson.day1

import sh.carson.*


fun main() {
    val input = inputLines(day = 1)
    var current = 50
    var counter = 0
    input.forEach { line ->
        val values = line.drop(1).toInt()
        for(i in 0 until values) {
            current += (if(line[0] == 'R') 1 else -1)
            if(current < 0) current += 100
            if(current > 99) current-=100
            if(current == 0) counter++
        }
    }
    println(counter)
}