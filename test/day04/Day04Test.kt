package day04

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import readTest

class Day04Test {
 private val day = Day04
 private val input = readTest(day.nb)


 @Test
 fun testDecodeData() {
  val decode = day.decodeData(input)
  assertEquals(6, decode.size)
 }

 @Test
 fun testCalcInstructions() {
  assertEquals(3, day.calcInstructions("rgbrgbrgbr"))
  assertEquals(2, day.calcInstructions("?rv"))
  assertEquals(5, day.calcInstructions("o??v???y"))
  assertEquals(4, day.calcInstructions("??bg?v??"))
  assertEquals(1, day.calcInstructions("??b?????"))
  assertEquals(1, day.calcInstructions("???"))
 }

 @Test
 fun testPart1() {
  assertEquals(16, day.part1(input))
 }

 @Test
 fun testPart1CountsDuplicateBarcodes() {
  assertEquals(3, day.part1(listOf("???", "???", "b")))
 }

 @Test
 fun testPart2() {
  val document = """
   rro??
   ?g
   ?g???
   ??r?????
   ??g?
   ??
   yy?v?o
   ???v
   b?g??
   ?y??v?or
   ????r?o
   ??
   ?????
   ?r??v?r
  """.trimIndent().lines()
  assertEquals(16, day.part2(document))
 }
}
