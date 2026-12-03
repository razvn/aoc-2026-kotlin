package day03

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import readTest

class Day03Test {
    private val day = Day03
    private val input = readTest(day.nb)

    @Test
    fun testPart1() {
        assertEquals(1, day.part1(input))

        assertEquals(2, day.part1(
            """
                #..#
                .##.
                .##.
                #..#
                 """.trimIndent().lines()
        ))

        assertEquals(5, day.part1(
            """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                 """.trimIndent().lines()
        ))

        assertEquals(30, day.part1(
            """
                #####
                #####
                #####
                #####
                #####
            """.trimIndent().lines()
        ))

    }

    @Test
    fun testPart2() {

        assertEquals(1, day.part2(
            """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent().lines()
        ))

        assertEquals(6, day.part2(
            """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
            """.trimIndent().lines()
        ))

        assertEquals(5, day.part2(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.trimIndent().lines()
        ))

        assertEquals(196, day.part2(
            """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """.trimIndent().lines()
        ))
    }
}
