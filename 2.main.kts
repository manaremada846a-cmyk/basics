#!/usr/bin/env kotlin


fun getSecondSmallest(arr: IntArray): Int {
    var smallest = Int.MAX_VALUE
    var second = Int.MAX_VALUE
    for (n in arr) {
        if (n < smallest) {
            second = smallest
            smallest = n
        } else if (n < second && n != smallest) {
            second = n
        }
    }
    return second
}

fun main() {
    println(getSecondSmallest(intArrayOf(1, 9, 0, 5, 4, 2)))   // 1
}