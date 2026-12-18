#!/usr/bin/env kotlin

fun countGeneral(arr: IntArray) {
    val counts = LinkedHashMap<Int, Int>()   // keeps first-appearance order
    for (n in arr) {
        counts[n] = (counts[n] ?: 0) + 1
    }
    for ((number, count) in counts) {
        println("$number->$count")
    }
}

fun main() {
    countGeneral(intArrayOf(1, 2, 3, 1, 3, 6))
}