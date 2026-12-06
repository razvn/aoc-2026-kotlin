package day05

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import readTest

class Day05Test {
 private val day = Day05
 private val input = readTest(day.nb)

 @Test
 fun testButtons() {
   val buttons = day.decodeData(listOf("[9]"))

  assertEquals(1, buttons.size)
 }

 @Test
 fun testDecodeData() {
  val decode = day.decodeData(input)
  assertEquals(6, decode.size)
 }

 @Test
 fun testPart1() {
  assertEquals(4268, day.part1(input))
 }

 @Test
 fun testPart2() {
  assertEquals(35332647, day.part2(input))
 }
}
