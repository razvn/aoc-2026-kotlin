package day02

import Day
import checkTest
import readInput
import readTest
import runPart

fun main() {
    val day = Day02
    println("\n===== AOC 2026 : ${day.nb} =====\n")

    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, 16 )
    checkTest(day::part2, listOf("rybryb"), 32)

    // val input = readTest(day.nb)
    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: 3529
    runPart(day::part2, input)  // Part 2: 5815
}

object Day02 : Day<Int, Int, List<Char>> {
    const val WAYPOINTS = "roygbv"

    override fun decodeData(input: List<String>): List<Char> {
        return input.first().toList()
    }

    override fun part1(input: List<String>): Int {
        val program = decodeData(input)
        return calcDistance(program)
    }

    override fun part2(input: List<String>): Int {
        val waypointMap = mapOf('r' to 6, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)
        val program = decodeData(input).sortedByDescending { waypointMap[it] ?: error("Invalid character $it") }
        return calcDistance(program)
    }

    private fun calcDistance(program: List<Char>): Int {
        var currentIndex = 0
        return program.sumOf { c ->
            val nextIndex = WAYPOINTS.indexOf(c).takeIf { it >= 0 }
                ?: error("Invalid character $c")
            val distance = (nextIndex - currentIndex).let {
                if (it == 0) WAYPOINTS.length else (it + WAYPOINTS.length) % WAYPOINTS.length
            }
            currentIndex = nextIndex
            distance
        }
    }
}
