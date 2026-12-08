package day08

import Day
import checkTest
import readInput
import readTest
import runPart
import java.time.LocalDateTime

fun main() {
    val day = Day08
    println("\n===== AOC 2026 : ${day.nb} : ${LocalDateTime.now()} =====\n")

    //Test input
    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, "dceacbed")
    checkTest(day::part2, testInput, "")

    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: gsqcjhtqgsjhtnct
    runPart(day::part2, input)  // Part 2:
}


object Day08 : Day<String, String, Day08.Problem> {
    data class Problem(val seed: String, val start: Int, val lenght: Int)
    override fun decodeData(input: List<String>): Problem {
        val seed = input.first().substringAfter("Seed: ")
        val start = input[1].substringAfter("Password start: ").toInt()
        val length = input[2].substringAfter("Password length: ").toInt()
        return Problem(seed, start, length)
    }

    override fun part1(input: List<String>): String {
        val problem = decodeData(input)
        var seed =  problem.seed
        var index = 0
        while (seed.length < problem.start + problem.lenght) {
            val new = newSeed(seed, index)
            seed += new
            index++
        }

        return seed.substring(problem.start-1, problem.start+problem.lenght-1)
    }

    private fun newSeed(seed: String, index: Int): String {
        return seed.substring(index,  index+index+1).reversed()
    }

    override fun part2(input: List<String>): String {

        return ""
    }
}
