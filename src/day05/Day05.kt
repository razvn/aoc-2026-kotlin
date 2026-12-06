package day05

import Day
import checkTest
import readInput
import readTest
import runPart
import java.time.LocalDateTime

fun main() {
    val day = Day05
    println("\n===== AOC 2026 : ${day.nb} : ${LocalDateTime.now()} =====\n")

    //Test input
    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, 4268)
    checkTest(day::part2, testInput, 35332647)

    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: 29137
    runPart(day::part2, input)  // Part 2: 39690633
}



object Day05 : Day<Int, Int, List<Day05.Button>> {
    override fun decodeData(input: List<String>): List<Button> {
        return input.first().split(" ").map {
            toButton(it.drop(1).dropLast(1))
        }
    }

    sealed class Button() {
        fun transform(value: Int): Int {
            return when (this) {
                is Digit -> value * 10 + this.value
                is Binary -> func(value, this.value)
                is Ternary -> func(this.oldValue, this.newValue, value)
                is Unary -> func(value)
            }
        }
        data class Digit(val value: Int) : Button()
        data class Binary(val value: Int, val func: (Int, Int) -> Int) : Button()
        data class Ternary(val oldValue: Int, val newValue: Int, val func: (Int, Int, Int) -> Int) : Button()
        data class Unary(val func: (Int) -> Int) : Button()
    }

    private fun toButton(s: String): Button {
        return when {
            s.startsWith("*") -> Button.Binary(s.drop(1).toInt(), Int::times)
            s.startsWith("/") -> Button.Binary(s.drop(1).toInt(), Int::div)
            s.contains("->") -> Button.Ternary(s.substringBefore("->").toInt(), s.substringAfter("->").toInt()) { old, new, value -> value.toString().replace(old.toString(), new.toString()).toInt() }
           s == "oct" -> Button.Unary { it.toString(8).toInt() }
            s == "bksp" -> Button.Unary { if (it >= 10) it.toString().dropLast(1).toInt() else 0 }
            else -> Button.Digit(s.toInt())
        }
    }

    override fun part1(input: List<String>): Int {
        val buttons = decodeData(input)
        var reached = setOf(0)
        var frontier = setOf(0)
        repeat(3) {
            frontier = frontier.flatMap { v -> buttons.map { it.transform(v) } }.toSet()
            reached = reached + frontier
        }
        return reached.sum()
    }

    override fun part2(input: List<String>): Int {
        val buttons = decodeData(input)
        val reached = mutableSetOf(0)
        val queue = ArrayDeque(listOf(0))
        while (queue.isNotEmpty()) {
            val v = queue.removeFirst()
            for (b in buttons) {
                val n = b.transform(v).takeIf { it <= 9999 } ?: continue
                if (reached.add(n)) queue.add(n)
            }
        }
        return reached.sum()
    }
}
