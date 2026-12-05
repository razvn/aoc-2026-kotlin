package day04

import Coordinates
import Day
import checkTest
import readInput
import readTest
import runPart

fun main() {
    val day = Day04
    println("\n===== AOC 2026 : ${day.nb} =====\n")

    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, 16)
    // checkTest(day::part2, testInput, 1)

    val input = readInput(day.nb)
    runPart(day::part1, input) //  8076
    runPart(day::part2, input) // 1520
}

object Day04 : Day<Int, Int, List<String>> {
    override fun decodeData(input: List<String>): List<String>  {
        return input
    }

    override fun part1(input: List<String>): Int  {
        return input.sumOf(::calcInstructions)
    }

    fun calcInstructions(line: String): Int {
        if (line.isEmpty()) return 0
        return (1..line.length).first { isValidPeriod(line, it) }
    }

    private fun isValidPeriod(line: String, period: Int): Boolean =
    (0 until period).all { slot ->
        line.slice(slot..line.lastIndex step period)
            .filter { it != '?' }
            .toSet().size <= 1
    }

    override fun part2(input: List<String>): Int {
        return calcInstructions(input.joinToString(""))
    }


}
