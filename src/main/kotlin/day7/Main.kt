package sh.carson.day7

import sh.carson.*
import kotlin.collections.map
import kotlin.math.pow

val ex = """
.......S.......
...............
.......^.......
...............
......^.^......
...............
.....^.^.^.....
...............
....^.^...^....
...............
...^.^...^.^...
...............
..^...^.....^..
...............
.^.^.^.^.^...^.
...............
""".trimIndent()

var options = mutableSetOf<String>()
var count = 0
fun tryCombination(dirs: String, grid: Array2D<Char>): Boolean { // 'dirs' is {L, R}
    val modifications = mutableMapOf<Coords2D, Char>()
    var index = 0
    for(row in 0 until grid.rows() - 1) {
        val positions = grid.getRow(row).withIndex()
        val nextMoves = positions.filter {
            modifications[p( row, it.index)] == '|' || it.value == 'S'
        }.map { it.index }
        for(position in nextMoves) {
            val pos = p(row + 1, position)
            if(grid[pos] != '^') {
                modifications[pos] = '|'
            } else {
                if(index >= dirs.length) {
                    return false // we didn't reach the bottom
                }
                val move = if(dirs[index++] == 'L') -1 else +1
                modifications[p(row + 1, position + move)] = '|'
            }
        }
    }
    count ++
    options += dirs.take(index)
    return true // we reached the bottom, this substring can't generate any more
}


fun main() {
    val grid = Array2D.from(input(day = 7, test = ex, useTest = false).lines(filterBlank = true).map { it.toList() })
    val needToTry = ArrayDeque<String>()
    needToTry.push("")
    while(needToTry.isNotEmpty()) {
        val trying = needToTry.pop()
        println(trying)
        val result = tryCombination(trying, grid)
        if(!result) {
            needToTry.push(trying + "L")
            needToTry.push(trying + "R")
        }
    }
    println(options.size)
    println(count)
}
