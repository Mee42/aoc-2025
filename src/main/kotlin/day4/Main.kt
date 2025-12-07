package sh.carson.day4

import sh.carson.*

val ex= """
   123 328  51 64 
    45 64  387 23 
     6 98  215 314
   *   +   *   +  
""".trimIndent()

//fun main() {
//    val grid = input(day= 6, test = ex, useTest = false).lines(filterBlank = true).map { line -> line.split(Regex("(?<=[0-9]) ")).filter(String::isNotBlank) }
//    grid.prin()
//    grid.transpose().map {
//        if(it.last() == "*") {
//            it.dropLast(1).map { it.toLong() }.product()
//        } else {
//            it.dropLast(1).map { it.toLong() }.sum()
//        }
//    }.sum().prin()
//}
fun main() {
    val grid = input(day = 6, test = ex, useTest = false).lines(filterBlank = true)
    for(x in grid) {
        println("\"$x\" ${x.length}")
    }
    val maxLength =  grid.maxBy { it.length }.length
    val newgrid = grid.map { it.padEnd(maxLength, ' ') }
    newgrid.prin()
    val transed = newgrid.transpose().prin()
    println()
    transed.split { it.all { it == ' ' } }.sumOf { it ->
        println("line:$it")
        if(it.size > 4) error("??")
        val all = it.mapNotNull {
            it.dropLast(1).filter { it != ' '}.joinToString("").trim().takeUnless { it.isBlank() }?.toLong().prin()
        }//.prin()
        if(it[0].last() == '*') all.product().prin() else all.sum().prin()
    }.prin()
}

fun <T> List<T>.split(predicate: (T) -> Boolean): List<List<T>> {
    val idx = this.indexOfFirst(predicate)
    return if (idx == -1) {
        listOf(this)
    } else {
        return listOf(this.take(idx)) + this.drop(idx + 1).split(predicate)
    }
}

