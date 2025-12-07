package sh.carson.day6

import sh.carson.*


// returns 'null' if they are not overlapping
fun merge(a: LongRange, b: LongRange): LongRange? {
    if(a.first in b && a.last in b) return b
    if(b.first in a && b.last in a) return a
    val dir = if(a.first != b.first) a.first < b.first else a.last < b.last
    val earlier = if(dir) a else b
    val later = if(dir) b else a
    if(earlier.last + 1 < later.first) return null // they do not overlap

    return (earlier.first .. later.last)
}

fun main() {

    val (inputA, inputB) = input(day = 5).split("\n\n")
    val ranges = inputA.lines().map {
        val (a, b) = it.longs(false)
        a..b
    }.toMutableList()
    inputB.longs().count {
        ranges.any { r -> it in r }
    }.prin("p1: ")

    repeat@ while(true) {
        outer@ for(i in 0 until ranges.size) {
            for(j in 0 until ranges.size) {
                if(i == j) continue
                val a = ranges[i]
                val b = ranges[j]
                val mergeResult = merge(ranges[i], ranges[j])
                if(mergeResult == null) continue

                ranges.remove(a)
                ranges.remove(b)
                ranges.add(mergeResult)
                break@outer
            }
            if(i == ranges.size - 1) {
                break@repeat
            }
        }
    }
    ranges.sumOf { it.last - it.first + 1 }.prin("p2: ")
}