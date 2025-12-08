package sh.carson.day8

import sh.carson.*
import kotlin.collections.map


fun main() = benchmark {
    val inp = input(day = 8).lines(true).map {
        val (x, y, z) = it.ints()
        Coords3D(x, y, z)
    }

    val networks = mutableListOf<MutableList<Coords3D>>()

    inp.forEach { networks.add(mutableListOf(it)) }

    permutations(inp, 2)
        .map { it.toSet() }.filter { it.size == 2}.toSet().toList()
        .map { it.toList() }
        .sortedBy { (a, b) -> a.distance(b) }
        .firstNotNullOf { (a, b) ->
            val aNetwork = networks.first { it.contains(a) }
            if(aNetwork.contains(b)) null
            else if(networks.size == 2) a.x.toLong() * b.x
            else {
                val bNetwork = networks.first { it.contains(b) }
                networks.removeIf { it.contains(b) } // search twice, whatever
                aNetwork.addAll(bNetwork)
                null
            }
        }.prin_u("p2: ")
}
