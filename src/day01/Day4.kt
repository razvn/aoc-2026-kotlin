package day01

import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer
import kotlin.math.pow

private fun lowerBound(arr: LongArray, key: Long): Int {
    var l = 0
    var r = arr.size
    while (l < r) {
        val m = (l + r) ushr 1
        if (arr[m] < key) l = m + 1 else r = m
    }
    return l
}

private fun upperBound(arr: LongArray, key: Long): Int {
    var l = 0
    var r = arr.size
    while (l < r) {
        val m = (l + r) ushr 1
        if (arr[m] <= key) l = m + 1 else r = m
    }
    return l
}

fun main2() {
    val line =
        "874324-1096487,6106748-6273465,1751-4283,294380-348021,5217788-5252660,828815656-828846474,66486-157652,477-1035,20185-55252,17-47,375278481-375470130,141-453,33680490-33821359,88845663-88931344,621298-752726,21764551-21780350,58537958-58673847,9983248-10042949,4457-9048,9292891448-9292952618,4382577-4494092,199525-259728,9934981035-9935011120,6738255458-6738272752,8275916-8338174,1-15,68-128,7366340343-7366538971,82803431-82838224,72410788-72501583"

    // parse ranges
    val parts = line.split(",")
    val ranges = ArrayList<Pair<Long, Long>>()
    var maxVal = 0L
    for (p in parts) {
        val sep = p.indexOf('-')
        val low = p.substring(0, sep).toLong()
        val high = p.substring(sep + 1).toLong()
        ranges.add(Pair(low, high))
        if (high > maxVal) maxVal = high
    }

    // generate all invalid numbers <= maxVal
    val list = ArrayList<Long>()
    var l = 1
    while (true) {
        val power = 10L.toDouble().pow(l.toDouble()).toLong()
        if (power + 1 > maxVal) break   // no more possible halves

        val start = if (l == 1) 0 else power / 10  // 10^(l-1)
        var a = start
        while (a < power) {
            val value = a * power + a
            if (value > maxVal) break
            list.add(value)
            a++
        }
        l++
    }

    val arr = list.toLongArray()
    // already sorted by construction, but sort to be safe
    java.util.Arrays.sort(arr)

    // prefix sums
    val pref = LongArray(arr.size + 1)
    for (i in arr.indices) {
        pref[i + 1] = pref[i] + arr[i]
    }

    var answer = 0L
    for ((low, high) in ranges) {
        val left = lowerBound(arr, low)
        val right = upperBound(arr, high)
        answer += pref[right] - pref[left]
    }

    println(answer)
}

private fun digits(x: Long): Int = x.toString().length

fun main() {
    val line =
        "874324-1096487,6106748-6273465,1751-4283,294380-348021,5217788-5252660,828815656-828846474,66486-157652,477-1035,20185-55252,17-47,375278481-375470130,141-453,33680490-33821359,88845663-88931344,621298-752726,21764551-21780350,58537958-58673847,9983248-10042949,4457-9048,9292891448-9292952618,4382577-4494092,199525-259728,9934981035-9935011120,6738255458-6738272752,8275916-8338174,1-15,68-128,7366340343-7366538971,82803431-82838224,72410788-72501583"
    if (line.isEmpty()) return

    // parse ranges
    val parts = line.split(",")
    val ranges = mutableListOf<Pair<Long, Long>>()
    var maxEnd = 0L
    for (p in parts) {
        val arr = p.split("-")
        val lo = arr[0].toLong()
        val hi = arr[1].toLong()
        ranges.add(lo to hi)
        if (hi > maxEnd) maxEnd = hi
    }

    // generate all numbers that are a block repeated at least twice
    val maxLen = digits(maxEnd)
    val limitL = maxLen / 2

    val set = HashSet<Long>()

    for (l in 1..limitL) {
        val start = Math.pow(10.0, (l - 1).toDouble()).toLong()
        val end = Math.pow(10.0, l.toDouble()).toLong() - 1
        for (base in start..end) {
            var valueStr = base.toString()
            var repeat = 0
            while (true) {
                repeat++
                if (repeat >= 2) {
                    val candidate = valueStr.repeat(repeat).toLong()
                    if (candidate > maxEnd) break
                    set.add(candidate)
                } else {
                    // still incomplete, just build the string for next repetition
                    // nothing to store yet
                }
            }
        }
    }

    val repeatingNumbers = set.toMutableList().sorted()

    // helper: lower bound binary search (first >= target)
    fun lowerBound(arr: List<Long>, target: Long): Int {
        var l = 0
        var r = arr.size
        while (l < r) {
            val mid = (l + r) ushr 1
            if (arr[mid] < target) l = mid + 1 else r = mid
        }
        return l
    }

    var total = 0L
    for ((lo, hi) in ranges) {
        var idx = lowerBound(repeatingNumbers, lo)
        while (idx < repeatingNumbers.size && repeatingNumbers[idx] <= hi) {
            total += repeatingNumbers[idx]
            idx++
        }
    }

    println(total)
}
