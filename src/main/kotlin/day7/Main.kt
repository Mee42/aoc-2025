package sh.carson.day7

import sh.carson.*
import kotlin.collections.map

fun main() {
    val inp = input(day = 7).lines()

    val childrenOf = { node: Coords2D ->
        if (inp[node.x + 1][node.y] == '^') {
            l(1, -1)
        } else {
            l(0)
        }.map { node + p(2, it) }
    }

    iterate(mapOf(p(1, inp[0].indexOf('S')) to 1L)) { nodes ->
        nodes.flatMap { node ->
            childrenOf(node.key).map { it to node.value }
        }.groupBy({ it.first }, { it.second }).mapValues { it.value.sum() }
    }.elementAt(inp.size / 2 - 2).map { it.value }.sum().prin()

}
