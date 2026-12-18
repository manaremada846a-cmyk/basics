#!/usr/bin/env kotlin

fun calculateEven(arr: IntArray): Int {
    var sum = 0
    for (n in arr) {
        if (n % 2 == 0) sum += n
    }
    return sum
}

fun main() {
    println(calculateEven(intArrayOf(1, 4, 2, 5, -1, 8)))   // 14
}