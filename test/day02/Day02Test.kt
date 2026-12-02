package day02

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import readTest

class Day02Test {
    private val day = Day02
    private val input = readTest(day.nb)

    @Test
    fun testPart1() {
        assertEquals(16, day.part1(input))
        assertEquals(11, day.part1(listOf("roygbv")))
        assertEquals(30, day.part1(listOf("vbgyor")))
        assertEquals(35, day.part1(listOf("vvvvvv")))

    }

    @Test
    fun testPart2() {
        assertEquals(32, day.part2(listOf("rybryb")))
        assertEquals(33, day.part2(listOf("vrvbvg")))
        assertEquals(55, day.part2(listOf("groovyyoyo")))
        assertEquals(103, day.part2(listOf("roygbvroygbvroygbv")))
    }
}
