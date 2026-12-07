package day06

import Coordinates
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import readTest

class Day06Test {
 private val day = Day06
 private val input = readTest(day.nb)


 @Test
 fun testDecodeData() {
  val decode = day.decodeData(input)
  assertEquals(9, decode.size)
 }

 @Test
 fun testPart1() {
  assertEquals(6, day.part1(input))
 }

 @Test
 fun testPart2() {
  assertEquals(Coordinates(12, 22), day.part2(input))
 }
}
