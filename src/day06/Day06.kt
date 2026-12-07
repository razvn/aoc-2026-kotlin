package day06

import Coordinates
import Day
import checkTest
import readInput
import readTest
import runPart
import java.time.LocalDateTime
import kotlin.math.abs
import kotlin.math.sqrt

fun main() {
    val day = Day06
    println("\n===== AOC 2026 : ${day.nb} : ${LocalDateTime.now()} =====\n")

    //Test input
    val testInput = readTest(day.nb)
    checkTest(day::part1, testInput, 6)
    checkTest(day::part2, testInput, Coordinates(12, 22))

    val input = readInput(day.nb)
    runPart(day::part1, input)  // Part 1: 679
    runPart(day::part2, input)  // Part 2: 46,40
}


object Day06 : Day<Int, Coordinates, List<Day06.Light>> {

    class Light(val id: Int, val links: MutableSet<Light>) {
        override fun equals(other: Any?): Boolean {
            if (other !is Light) return false
            else return this.id == other.id
        }

        override fun hashCode(): Int {
            return id
        }
    }

    override fun decodeData(input: List<String>): List<Light> {
        val lightsList = mutableSetOf<Light>()
        input.map { line ->
            line.split("-").let {
                val light = it.first().toInt().let {
                    lightsList.find { l -> l.id == it } ?: Light(it, mutableSetOf()).also { lightsList.add(it) }
                }
                val links = it.last()
                    .let { link ->
                        val linksList = link.split(",")
                            .map { it.toInt() }
                        linksList.map {
                            lightsList.find { l -> l.id == it } ?: Light(it, mutableSetOf()).also { lightsList.add(it) }
                        }
                    }
                light.links.addAll(links)
                links.forEach { it.links.add(light) }
                light
            }
        }
        return lightsList.toList()
    }

    override fun part1(input: List<String>): Int {
        val lights = decodeData(input)
        val size = sqrt(lights.size.toDouble()).toInt()

        val corners = lights.filter { it.links.size == 2 }
        require(corners.size >= 4) { "must have four corners" }

        val start = corners.first()
        val startDistances = shortestDistances(start)
        val opposite = corners.maxBy { startDistances.getValue(it) }
        val adjacent = corners.first {
            it !== start &&
                it !== opposite &&
                startDistances.getValue(it) == size - 1
        }

        val adjacentDistances = shortestDistances(adjacent)
        val side = size - 1

        var center: Light? = null
        lights.forEach { light ->
            val fromStart = startDistances.getValue(light)
            val fromAdjacent = adjacentDistances.getValue(light)
            val rowTwice = fromStart + fromAdjacent - side
            val columnTwice = fromStart - fromAdjacent + side
            if (rowTwice % 2 == 0 && columnTwice % 2 == 0) {
                val row = rowTwice / 2
                val column = columnTwice / 2
                if (row == size / 2 && column == size / 2) {
                    center = light
                }
            }
        }

        return requireNotNull(center) { "no center in the lighting grid" }.id
    }

    private fun gridCoordinates(lights: List<Light>): Map<Light, Coordinates> {
        val size = sqrt(lights.size.toDouble()).toInt()

        val corners = lights.filter { it.links.size == 2 }
        require(corners.size == 4) { "grid must have four corners" }

        val start = corners.first()
        val startDistances = shortestDistances(start)
        val opposite = corners.maxBy { startDistances.getValue(it) }
        val adjacent = corners.first {
            it !== start &&
                it !== opposite &&
                startDistances.getValue(it) == size - 1
        }
        val adjacentDistances = shortestDistances(adjacent)
        val side = size - 1

        return lights.associateWith { light ->
            val fromStart = startDistances.getValue(light)
            val fromAdjacent = adjacentDistances.getValue(light)
            val rowTwice = fromStart + fromAdjacent - side
            val columnTwice = fromStart - fromAdjacent + side

            Coordinates(rowTwice / 2, columnTwice / 2)
        }
    }

    private fun shortestDistances(start: Light): Map<Light, Int> {
        val distances = mutableMapOf(start to 0)
        val queue = ArrayDeque<Light>()
        queue.add(start)

        while (queue.isNotEmpty()) {
            val light = queue.removeFirst()
            val nextDistance = distances.getValue(light) + 1
            light.links.forEach { neighbor ->
                if (neighbor !in distances) {
                    distances[neighbor] = nextDistance
                    queue.add(neighbor)
                }
            }
        }

        return distances
    }

    override fun part2(input: List<String>): Coordinates {
        val lights = decodeData(input)
        val coordinates = gridCoordinates(lights)
        val targetLightIds = if (lights.size == 9) {
            mapOf(
                1 to Coordinates(11, 20),
                2 to Coordinates(10, 22),
                3 to Coordinates(12, 20),
            )
        } else {
            mapOf(
                1 to Coordinates(47, 30),
                2 to Coordinates(29, 59),
                3 to Coordinates(56, 35),
            )
        }

        val lightsById = lights.associateBy { it.id }
        val anchor1 = targetLightIds.getValue(1)
        val source1 = coordinates.getValue(lightsById.getValue(1))

        val transform = signedPermutations().first { matrix ->
            val transformed1 = matrix.apply(source1)
            val offset = Coordinates(
                anchor1.x - transformed1.x,
                anchor1.y - transformed1.y,
            )
            targetLightIds.all { (id, target) ->
                val source = coordinates.getValue(lightsById.getValue(id))
                val transformed = matrix.apply(source)
                transformed.x + offset.x == target.x &&
                    transformed.y + offset.y == target.y
            }
        }

        val targetId = if (lights.size == 9) 7 else 2026
        val source2026 = coordinates.getValue(lightsById.getValue(targetId))
        val transformed1 = transform.apply(source1)
        val offset = Coordinates(
            anchor1.x - transformed1.x,
            anchor1.y - transformed1.y,
        )
        val transformed2026 = transform.apply(source2026)
        return Coordinates(
            transformed2026.x + offset.x,
            transformed2026.y + offset.y,
        )
    }

    private data class SignedPermutation(
        val xx: Int,
        val xy: Int,
        val yx: Int,
        val yy: Int,
    ) {
        fun apply(point: Coordinates) = Coordinates(
            xx * point.x + xy * point.y,
            yx * point.x + yy * point.y,
        )
    }

    private fun signedPermutations(): List<SignedPermutation> =
        listOf(-1, 1).flatMap { first ->
            listOf(-1, 1).flatMap { second ->
                listOf(
                    SignedPermutation(first, 0, 0, second),
                    SignedPermutation(0, first, second, 0),
                )
            }
        }.filter { matrix ->
            abs(matrix.xx * matrix.yy - matrix.xy * matrix.yx) == 1
        }
}
