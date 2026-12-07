package day07

import Coordinates
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import readTest

class Day07Test {
 private val day = Day07
 private val input = readTest(day.nb)


 @Test
 fun testDecodeData() {
  val decode = day.decodeData(input)
  assertEquals(9, decode.size)
 }

 @Test
 fun testPart1() {
  assertEquals("10185,13797", day.part1String(input))
 }

 @Test
 fun testPart2() {
  assertEquals(0, day.part2(input))
 }
}
