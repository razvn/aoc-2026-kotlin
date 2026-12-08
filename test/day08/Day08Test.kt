package day08

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import readTest

class Day08Test {
 private val day = Day08
 private val input = readTest(day.nb)


 @Test
 fun testDecodeData() {
  val decode = day.decodeData(input)
  assertTrue(decode.seed.isNotEmpty())
  assertTrue(decode.start >= 0)
  assertTrue(decode.lenght > 0)
 }

 @Test
 fun testPart1() {
  assertEquals("dceacbed", day.part1(input))
 }

 @Test
 fun testPart2() {
  assertEquals("", day.part2(input))
 }
}
