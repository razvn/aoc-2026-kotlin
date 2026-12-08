package day07

import Coordinates
import Day
import checkTest
import readInput
import readTest
import runPart
import java.time.LocalDateTime

fun main() {
    val day = Day07
    println("\n===== AOC 2026 : ${day.nb} : ${LocalDateTime.now()} =====\n")

    //Test input
    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, "10185,13797")
    checkTest(day::part2, testInput, "")

    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: 10185,13797
    runPart(day::part2, input)  // Part 2:
}


object Day07 : Day<String, String, Map<String, Day07.Location>> {
    class Location(
        val name: String,
        var coord: Coordinates = Coordinates.zero,
        var rel1: Location? = null,
        var rel2: Location? = null
    ) {
        fun realCoord(): Coordinates = when {
            rel1 != null && rel2 != null -> ((rel1?.realCoord() ?: Coordinates.zero) + (rel2?.realCoord() ?: Coordinates.zero)) / 2
            rel1 != null -> coord + (rel1?.realCoord() ?: Coordinates.zero)
            else -> coord
        }

        override fun equals(other: Any?): Boolean {
            if (other is Location) {
                return this.name == other.name
            } else return super.equals(other)
        }

        override fun hashCode(): Int {
            return name.hashCode()
        }
    }

    override fun decodeData(input: List<String>): Map<String, Location> {
        val locations = mutableMapOf<String, Location>()
        input.map { line ->
            val name = line.substringBefore(" is")
            var rel1: Location? = null
            var rel2: Location? = null
            val coord = when {
                " at " in line -> line.substringAfter(" at ").split(",")
                    .let { (x, y) -> Coordinates(x.toInt(), y.toInt()) }

                " between " in line -> line.substringAfter(" between ").split(" and ").let { (l1, l2) ->
                    rel1 = locations.getOrPut(l1) { Location(l1) }
                    rel2 = locations.getOrPut(l2) { Location(l2) }
                    Coordinates(0, 0)

                }

                " from " in line -> line.substringAfter(" from ").let { l1 ->
                    rel1 = locations.getOrPut(l1) { Location(l1) }
                    line.substringAfter(" is ")
                        .substringBefore(" ")
                        .split(",").let { (x, y) ->
                            Coordinates(x.toInt(), y.toInt())
                        }
                }

                else -> Coordinates(0, 0)
            }

            if (locations.containsKey(name)) {
                val existing = locations.getValue(name)
                if (existing.coord == Coordinates(0, 0)) {
                    existing.coord= coord
                    existing.rel1 = rel1 ?: existing.rel1
                    existing.rel2 = rel2 ?: existing.rel2
                }
            } else locations[name] = Location(name, coord, rel1, rel2)
        }

        return locations.toMap()
    }

    override fun part1(input: List<String>): String {
        val locations = decodeData(input)
        val shovel = locations["SHOVEL"]!!

        return shovel.realCoord().let { "${it.x},${it.y}" }
    }

    override fun part2(input: List<String>): String {
        val locations = decodeData(input)
        return ""
    }
}
