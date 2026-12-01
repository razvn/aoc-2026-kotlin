package day01

import Day
import checkTest
import readInput
import readTest
import runPart
import kotlin.collections.eachCount
import kotlin.collections.sortedBy
import kotlin.math.abs

fun main() {
    val day = Day01
    println("\n===== AOC 2026 : ${day.nb} =====\n")

    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, 186276)
    checkTest(day::part2, testInput, 193050)

    // val input = readTest(day.nb)
    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: 33712536
    /// val input = readTest(day.nb)
    runPart(day::part2, input)  // Part 2: 20373490
}

object Day01 : Day<Int, Int, List<Int>> {

    override fun decodeData(input: List<String>): List<Int> {
        return input.map {
            it.toInt()
        }.groupingBy { it }.eachCount().entries.sortedBy { it.value }.map { it.key }
    }

    override fun part1(input: List<String>): Int {
        val input = decodeData(input)
        val maxCount = input.takeLast(3)

        return maxCount.reduce { acc, i -> acc * i }
    }

    override fun part2(input: List<String>): Int {
        val input = decodeData(input)
        val minCount = input.take(3)

        return minCount.reduce { acc, i -> acc * i }
    }
}
