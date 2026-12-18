#!/usr/bin/env kotlin

fun getDistinctNumbers(arr: IntArray) {
    val distinct = arr.distinct()
    println("The number of distinct numbers is ${distinct.size}")
    println("The distinct numbers are: ${distinct.joinToString(" ")}")
}

fun main() {
    getDistinctNumbers(intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2))
}