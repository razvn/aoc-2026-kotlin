package day03

import Coordinates
import Day
import checkTest
import readInput
import readTest
import runPart
import kotlin.math.absoluteValue

fun main() {
    val day = Day03
    println("\n===== AOC 2026 : ${day.nb} =====\n")

    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, 1 )
    checkTest(day::part2, testInput, 1)

    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: 327
    runPart(day::part2, input)  // Part 2: 1242
}

object Day03 : Day<Int, Int, List<Coordinates>> {
    override fun decodeData(input: List<String>): List<Coordinates> {
        return input.mapIndexed { indexY, line ->
            line.mapIndexed { indexX, ch ->
                when (ch) {
                    '#' -> Coordinates(indexX, indexY)
                    else -> null
                }
            }.filterNotNull()
        }.flatten()
    }

    override fun part1(input: List<String>): Int {
        val trees = decodeData(input)

        val squares = trees.map { tree ->
            tree to calcSquares(tree, trees.filter { it.y >= tree.y })
        }.toMap()
        return squares.values.sum()
    }

    private fun calcSquares(a: Coordinates, trees: List<Coordinates>): Int {
        val nbOfSquares = trees
            .filter { it.y == a.y  && it.x > a.x }
            .map { b ->
                val distace = a.distanceTo(b).x.absoluteValue
                val c = trees.firstOrNull { it.x == a.x && it.y == a.y + distace }
                if (c == null)  0 else {
                    val d = trees.firstOrNull { it.x == a.x + distace && it.y == a.y + distace }
                    if (d == null)  0 else 1
                }
        }

        return nbOfSquares.sum()
    }

    override fun part2(input: List<String>): Int {
        val trees = decodeData(input)
        val treeSet = trees.toSet()
        val size = (trees.maxOfOrNull { maxOf(it.x, it.y) } ?: 0)

        return trees.sumOf { a ->
            var count = 0
            for (dx in 1..size) for (dy in 0..size) {
                val b = Coordinates(a.x + dx, a.y + dy)
                val c = Coordinates(b.x - dy, b.y + dx)
                val d = Coordinates(a.x - dy, a.y + dx)
                if (b in treeSet && c in treeSet && d in treeSet) count++
            }
            count
        }
    }
}
